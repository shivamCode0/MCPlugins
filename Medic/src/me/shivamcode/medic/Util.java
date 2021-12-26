package me.shivamcode.medic;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Util {

	public static double round(double d) {
		return Math.round(d * 1000) / 1000.0d;
	}

	public static String formatLevel(double level, double total, int width) {
//		if (level < 0)
//			throw new Error("Level is less than 0");
//		if (level > total)
//			throw new Error("Level is greater than total");

		int amtColor = (int) Math.max(((int) width * (level / total)), width);
		int amtBlank = Math.max(width - amtColor, 0);

		String s = "" + (level > 0 ? ChatColor.GREEN : ChatColor.RED) + ":".repeat(amtColor) + ChatColor.DARK_GRAY
				+ ":".repeat(amtBlank) + ChatColor.RESET;

		return s;
	}

	public static String formatNumNicely(double level, double total, int width) {
		return "" + round(level) + "/" + round(total) + " " + ChatColor.GRAY + "(" + formatLevel(level, total, width)
				+ ChatColor.GRAY + ")";
	}

	public static String formatNumNicely(double level, double total) {
		return formatNumNicely(level, total, 20);
	}

	public static String formatNumNicely(double level) {
		return formatNumNicely(level, 20);
	}

	@SuppressWarnings("deprecation")
	public static double getMaxHealth(Player p) {
		try {
			return p.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
		} catch (NoClassDefFoundError err) {
			if (Medic.DEBUG_MODE)
				Bukkit.getLogger().info("Using deprecated getMaxHealth");
			return p.getMaxHealth();
		} catch (Exception | Error err) {
			err.printStackTrace();
			Bukkit.getLogger().info("Using deprecated getMaxHealth (Other Error)");
			return p.getMaxHealth();
		}
	}

	@SuppressWarnings("deprecation")
	public static void setMaxHealth(Player p, double d) {
		try {
			p.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(d);
		} catch (NoClassDefFoundError err) {
			if (Medic.DEBUG_MODE)
				Bukkit.getLogger().info("Using deprecated setMaxHealth");
			p.setMaxHealth(d);
		} catch (Exception | Error err) {
			err.printStackTrace();
			Bukkit.getLogger().info("Using deprecated setMaxHealth (Other Error)");
			p.setMaxHealth(d);
		}
	}

	public static void sendDividingBar(CommandSender sender) {
		sendDividingBar(sender, 30);
	}

	public static void sendDividingBar(CommandSender sender, int size) {
		String bar = (ChatColor.RED + "-" + ChatColor.WHITE + "-").repeat((size + (size % 2)) / 2);
		sender.sendMessage(size % 2 == 1 ? bar.substring(1) : bar);
	}

}
