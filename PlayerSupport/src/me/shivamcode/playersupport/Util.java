package me.shivamcode.playersupport;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class Util {
	private static SettingsManager sm = SettingsManager.getInstance();

	private static ConfigurationSection getUsers() {
		ConfigurationSection users = sm.getData().getConfigurationSection("users");
		if (users != null)
			return users;
		else {
			sm.getData().createSection("users");
			sm.saveData();
			return getUsers();
		}
	}

	public static double getMultiplier(Player p) {
		double d = getUsers().getDouble(p.getUniqueId().toString());
		if (d == 0d) d = 1d;
		return d;
	}

	public static void setMultiplier(Player p, double d) {
		getUsers().set(p.getUniqueId().toString(), d);
		sm.saveData();
	}
}
