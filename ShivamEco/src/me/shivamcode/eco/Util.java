package me.shivamcode.eco;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;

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

	private ConfigurationSection pd() {
		var temp = sm.get("playerdata").getConfigurationSection("player-data");
		if (temp == null) {
			sm.get("playerdata").createSection("player-data");
			sm.save("playerdata");
			return pd();
		} else return temp;
	}

	public double getBalance(OfflinePlayer p) {
		return pd().getDouble(p.getUniqueId().toString(), 0);
	}

	public void setBalance(OfflinePlayer p, double d) {
		pd().set(p.getUniqueId().toString(), d);
	}

}
