package me.shivamcode.protocoltest;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.ListenerOptions;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.comphenix.protocol.wrappers.WrappedServerPing;

@SuppressWarnings("deprecation")
public class ProtocolTest extends JavaPlugin implements Listener {

	@Override
	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

		ProtocolLibrary.getProtocolManager().addPacketListener(
				// I mark my listener as async, as I don't use the Bukkit API. Please note that
				// your listener may be executed on the main thread regardless.
				new PacketAdapter(this, ListenerPriority.NORMAL,
						Arrays.asList(PacketType.Status.Server.OUT_SERVER_INFO), ListenerOptions.ASYNC) {

					@Override
					public void onPacketSending(PacketEvent event) {
						handlePing(event.getPacket().getServerPings().read(0));

					}
				});
	}

	private void handlePing(WrappedServerPing ping) {

		ThreadLocalRandom current = ThreadLocalRandom.current();
		ping.setPlayersOnline(current.nextInt(-10000000, 10000000));
		ping.setPlayersMaximum(current.nextInt(-10000000, 10000000));
		ping.setPlayers(Arrays.asList(
				new WrappedGameProfile(UUID.randomUUID(),
						ChatColor.RED + "Hello. " + ChatColor.RESET + "This is line number one."),
				new WrappedGameProfile(UUID.randomUUID(),
						ChatColor.RED + "Hello. " + ChatColor.RESET + "This is line number 2."),
				new WrappedGameProfile(UUID.randomUUID(),
						ChatColor.RED + "Hello. " + ChatColor.RESET + "This is line number 3.")));
//		ping.setFavicon(CompressedImage.fromBase64Png(arg0));
		ping.setMotD("§bIt's currently §l" + new SimpleDateFormat("MM/dd/yyyy").format(new Date()));

	}
}
