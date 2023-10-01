package me.shivamcode.votes;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextColor;

public class Util {

	private Main p;
	private SettingsManager sm;
	private static Util instance = new Util();

	public static Util getInstance() {
		return instance;
	}

	public void setup(Main p) {
		this.p = p;
		sm = SettingsManager.getInstance();
	}

	public void sendVoteInfo(CommandSender s, Player p) {
		s.sendMessage(Component.text().color(TextColor.fromCSSHexString("#1fedbd")).content("Player ")
				.append(p.displayName()).append(Component.text(" has "))
				.append(Component.text("" + Math.round(Math.floor(VaultEcon.getEconomy().getBalance(p))))
						.color(TextColor.fromCSSHexString("#33ed1f")))
				.append(Component.text(" tokens.")).append(Component.newline())
				.append(Component.text("To view detailed voting info and history, click ")
						.color(TextColor.fromCSSHexString("#1fedbd"))
						.append(Component.text("[HERE]").color(TextColor.fromCSSHexString("#e6f542"))
								.clickEvent(ClickEvent.openUrl("https://mc.shivamgames.ga/viewvotes?u=" + p.getName())))
						.append(Component.text("."))));

	}

//	public int getVotes(Player p) {
//		int c = sm.get("playerdata").getConfigurationSection("player-votes").getInt(p.getUniqueId().toString(), 0);
//		int c2 = sm.get("playerdata").getConfigurationSection("player-votes-username").getInt(p.getName().toLowerCase(),
//				0);
//		if (c2 != 0) {
//			c += c2;
//			sm.get("playerdata").getConfigurationSection("player-votes-username").set(p.getName().toLowerCase(), 0);
//			sm.get("playerdata").getConfigurationSection("player-votes").set(p.getUniqueId().toString(), c);
//			sm.save("playerdata");
//		}
//		return c;
//	}

}
