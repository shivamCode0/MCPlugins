package me.shivamcode.rsp.p1;

import java.util.List;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.reflect.StructureModifier;

public abstract class ClientItemFilter {

	public ClientItemFilter(JavaPlugin pluginInstance, ProtocolManager protocolManager) {
		PacketAdapter.AdapterParameteters params = PacketAdapter.params().plugin(pluginInstance)
				.listenerPriority(ListenerPriority.HIGH)
				.types(PacketType.Play.Server.SET_SLOT, PacketType.Play.Server.WINDOW_ITEMS);

		protocolManager.addPacketListener(new PacketAdapter(params) {
			@Override
			public void onPacketSending(PacketEvent event) {
//				if (!event.getPlayer().getName().equals("shivamCode")) return;

				PacketContainer packet = event.getPacket().deepClone();

				if (event.getPacketType() == PacketType.Play.Server.SET_SLOT
						&& event.getPlayer().getGameMode() != GameMode.CREATIVE) {
					StructureModifier<ItemStack> itemModifier = packet.getItemModifier();
					for (int i = 0; i < itemModifier.size(); i++) {
						ItemStack itemStack = itemModifier.read(i);
						if (itemStack != null && itemStack.getType() != Material.AIR) {
							filterItem(itemStack);
						}
					}
				}

				else if (event.getPacketType() == PacketType.Play.Server.WINDOW_ITEMS
						&& event.getPlayer().getGameMode() != GameMode.CREATIVE) {
							StructureModifier<List<ItemStack>> itemArrayModifier = packet.getItemListModifier();
							for (int i = 0; i < itemArrayModifier.size(); i++) {
								List<ItemStack> itemStacks = itemArrayModifier.read(i);
								if (itemStacks != null) {
									for (int j = 0; j < itemStacks.size(); j++) {
										ItemStack itemStack = itemStacks.get(j);
										if (itemStack != null && itemStack.getType() != Material.AIR) {
											filterItem(itemStack);
										}
									}
								}
							}
						}

				event.setPacket(packet);
			}
		});
	}

	abstract void filterItem(ItemStack itemStack);
}