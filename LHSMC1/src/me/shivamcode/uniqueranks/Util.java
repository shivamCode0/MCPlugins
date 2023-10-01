package me.shivamcode.uniqueranks;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class Util {
	private static SettingsManager sm = SettingsManager.getInstance();

	private static ConfigurationSection getRanks() {
		ConfigurationSection ranks = sm.getData().getConfigurationSection("ranks");
		if (ranks != null)
			return ranks;
		else {
			sm.getData().createSection("ranks");
			sm.saveData();
			return getRanks();
		}
	}

	private static ConfigurationSection getPlayers() {
		ConfigurationSection players = sm.getData().getConfigurationSection("players");
		if (players != null)
			return players;
		else {
			sm.getData().createSection("players");
			sm.saveData();
			return getPlayers();
		}
	}

	public static boolean rankExists(String rank) {
		return getRanks().contains(rank);
	}

	public static void createRank(String rank, String prefix) {
		ConfigurationSection rs = getRanks().createSection(rank);
		rs.set("prefix", prefix);
		sm.saveData();
		sm.reloadData();
	}

	public static void deleteRank(String rank) {
		getRanks().set(rank, null);
		sm.saveData();
		sm.reloadData();
	}

	public static void setPrefix(String rank, String prefix) {
		ConfigurationSection rs = getRanks().getConfigurationSection(rank);
		rs.set("prefix", prefix);
		sm.saveData();
		sm.reloadData();
	}

	public static List<String> listRanks() {
		Set<String> s = getRanks().getKeys(false);
		List<String> l = new ArrayList<String>();
		l.addAll(s);
		return l;
	}

	public static String getPrefix(String rank) {
		ConfigurationSection rs = getRanks().getConfigurationSection(rank);
		return rs == null ? null : rs.getString("prefix");
	}

	public static String getPrefix(Player p) {
		return getPrefix(getPlayerRank(p));
	}

	public static void setRank(Player p, String rank) {
		ConfigurationSection ps = getPlayers().createSection(p.getUniqueId().toString());
		ps.set("rank", rank);
		ps.set("username", p.getName());
		p.setPlayerListName(getFullDName(p));
		sm.saveData();
		sm.reloadData();
	}

	public static String getPlayerRank(Player p) {
		String uuid = p.getUniqueId().toString();
		if (getPlayers().contains(uuid)) {
			ConfigurationSection ps = getPlayers().getConfigurationSection(uuid);
			return ps.getString("rank");
		} else {
			setRank(p, "default");
			return "default";
		}

	}

	public static String getFullDName(Player p) {
		String prefix = getPrefix(p);
		if (prefix == null)
			return p.getDisplayName();
		else return prefix + " " + p.getDisplayName();
	}
}
