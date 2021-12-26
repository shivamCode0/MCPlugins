package me.shivamcode.medic;

import org.bukkit.ChatColor;

public class Util {
	static String repeat(String s, int i) {
		StringBuilder str = new StringBuilder();
		for (int j = 0; j < i; j++)
			str.append(s);
		return str.toString();
	}

	public static double round(double d) {
		return Math.round(d * 1000) / 1000.0d;
	}

	public static String formatLevel(double level, double total, int width) {
//		if (level < 0)
//			throw new Error("Level is less than 0");
		if (level > total)
			throw new Error("Level is greater than total");

		int amtColor = (int) ((int) width * (level / total));
		int amtBlank = width - amtColor;

		String s = "" + (level > 0 ? ChatColor.GREEN : ChatColor.RED) + repeat(":", amtColor) + ChatColor.DARK_GRAY
				+ repeat(":", amtBlank) + ChatColor.RESET;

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
}
