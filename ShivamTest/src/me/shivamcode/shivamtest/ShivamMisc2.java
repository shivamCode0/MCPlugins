package me.shivamcode.shivamtest;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitRunnable;

import me.clip.placeholderapi.PlaceholderAPI;
import me.shivamcode.shivamtest.NoFlashPacket.ScoreboardTextProvider;

public class ShivamMisc2 implements Listener {

	private Main m;

	private NoFlashPacket nf = null;

	int temp1 = 0;

	private String formatText(String s) {
		return s.replaceAll("_CA_", temp1 % 2 == 0 ? "§c" : "§f").replaceAll("_CB_", temp1 % 2 == 0 ? "§f" : "§c");

	}

	private void updateTemp() {

		new BukkitRunnable() {

			@Override
			public void run() {
				temp1 = (temp1 + 1) % 6;

			}
		}.runTaskLater(m, 2);

	}

	public ShivamMisc2(Main m) {
		this.m = m;

		nf = NoFlashPacket.start(m, new ScoreboardTextProvider() {

			@Override
			public List<String> getScoreboardText() {
				var a = Arrays.asList( //
						"_CB_§l§m⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯§r", //
						"", //
						"_CA_Time:", //
						"_CB_%localtime_time_h:mm a%", //
						"", //
						"_CA_Votes:", //
						"_CB_Error, use /votes", //
						"", //
						"_CA_Tokens:", //
						"_CB_%localtime_time_h:mm a%", //
						"", //
						"_CA_§l§m⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯§r" //
				);
				return a.stream().map(v -> formatText(v)).collect(Collectors.toList());
			}

			@Override
			public String getScoreboardTitle() {
				updateTemp();
				return formatText("_CA_ShivamGames");
			}

			@Override
			public String format(Player p, String row) {
				return PlaceholderAPI.setPlaceholders(p, row);
			}
		}, 10);

	}

	@EventHandler
	public void on(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		if (nf != null) if (!nf.hasPlayer(p)) nf.addPlayer(p);
	}

	@EventHandler
	public void on(PlayerQuitEvent e) {
		Player p = e.getPlayer();
		if (nf != null) if (nf.hasPlayer(p)) nf.removePlayer(p);
	}

}
