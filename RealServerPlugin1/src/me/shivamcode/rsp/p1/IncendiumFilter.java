package me.shivamcode.rsp.p1;

import java.util.ArrayList;

import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.ProtocolManager;

public class IncendiumFilter extends ClientItemFilter {

	public IncendiumFilter(JavaPlugin pluginInstance, ProtocolManager protocolManager) {
		super(pluginInstance, protocolManager);
	}

	@SuppressWarnings("deprecation")
	@Override
	void filterItem(ItemStack is) {

		if (is.getLore() == null) return;
		for (String s : is.getLore()) {
			if (ChatColor.stripColor(s).contains("Incendium")) {
				var a = new ArrayList<String>();
				for (String s2 : is.getLore()) {
					var temp = ChatColor.stripColor(s2).trim().toLowerCase();
					boolean b = temp.contains("incendium") || temp.isBlank() || temp.contains("patron item");
					if (!b) a.add(s2);
				}
				a.add("§6§lNOTE: §r§6The special effects are");
				a.add("§6temporarily disabled");
				is.setLore(a);
				break;
			}
		}

	}
}