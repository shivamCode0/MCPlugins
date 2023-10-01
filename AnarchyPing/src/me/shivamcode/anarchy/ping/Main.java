package me.shivamcode.anarchy.ping;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerCommandSendEvent;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.wrappers.WrappedServerPing;

public class Main extends JavaPlugin implements Listener {

	private SettingsManager sm;

	@SuppressWarnings("deprecation")
	public void onEnable() {
		this.sm = SettingsManager.getInstance();
		sm.setup(this, "pinginfo");
		Bukkit.getLogger().info("Enabled rsp ping");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

		ProtocolManager manager = ProtocolLibrary.getProtocolManager();
		manager.addPacketListener(
				new PacketAdapter(this, ListenerPriority.NORMAL, PacketType.Status.Server.OUT_SERVER_INFO) {
					@Override
					public void onPacketSending(PacketEvent event) {
						if (event.getPacketType().equals(PacketType.Status.Server.OUT_SERVER_INFO)) {
							final WrappedServerPing ping = event.getPacket().getServerPings().read(0);
							ping.setPlayersMaximum(ping.getPlayersOnline() + 1);
							ping.setMotD("§5§lUnbound57 §f- §c1.19 Anarchy" + "\n§fThis is a NEW server");

						}
					}
				});

	}

	@EventHandler
	public void on(PlayerCommandSendEvent e) {
		Player p = e.getPlayer();
		if (p.isOp()) return;
		e.getCommands().clear();
	}

	@EventHandler
	public void on(PlayerCommandPreprocessEvent e) {
		Player p = e.getPlayer();
		if (p.isOp()) return;
		String cmd = e.getMessage().split(" ", 2)[0].substring(1);
		boolean cancel = false;
		if (cmd.contains(":")) cancel = true;
		if (Arrays.asList("pl", "ver", "version").contains(cmd)) cancel = true;
		if (cancel) {
			e.setCancelled(true);
			p.sendMessage("Unknown command. Type \"/help\" for help.");
		}
	}
}
