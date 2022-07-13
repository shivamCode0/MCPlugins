package me.shivamcode.votes;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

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

	public Map<String, Integer> convert(Map<String, Object> map) {
		Map<String, Integer> result = new HashMap<String, Integer>();
		for (Map.Entry<String, Object> entry : map.entrySet()) result.put(entry.getKey(), (int) entry.getValue());
		return result;
	}

	public void sendVoteInfo(CommandSender s, Player p) {
		var map = getPlayerMap(p.getName());

		var sorted1 = map.entrySet().stream().sorted((new Comparator<Entry<String, Integer>>() {
			public int compare(Entry<String, Integer> i1, Entry<String, Integer> i2) {
				return i2.getValue().compareTo(i1.getValue());
			}
		})).collect(Collectors.toList());

		int total = map.values().stream().reduce(0, Integer::sum);
		sorted1.add(0, Map.entry("total", total));

		var sorted2 = sorted1.stream().map(e -> " - §a" + humanize(e.getKey()) + ": §f" + e.getValue())
				.collect(Collectors.toList());

		s.sendMessage("§bVotes for §r" + p.getDisplayName());
		for (var entry : sorted2) s.sendMessage(entry);
		s.sendMessage("§bTo vote, use /vote and click the links!");

	}

	private String humanize(String str) {
		var frags = str.split("_");
		for (int i = 0; i < frags.length; i++)
			frags[i] = frags[i].substring(0, 1).toUpperCase() + frags[i].substring(1);

		return StringUtils.join(frags, " ");
	}

	public Map<String, Integer> getPlayerMap(String p) {
		p = p.toLowerCase().replace('暕', '.');
		var pVotes = sm.get("playerdata").getConfigurationSection("player-votes");
		if (pVotes.getConfigurationSection(p) == null) pVotes.createSection(p);
		var a = convert(pVotes.getConfigurationSection(p).getValues(false));
		return a.entrySet().stream().map(e -> Map.entry(e.getKey().replace('暕', '.'), e.getValue()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}

//	public Map<String, Integer> getPlayerMap(Player p) {
//		return getPlayerMap(p.getName());
//	}
}
