package me.shivamcode.shivamplugin;

import java.util.Arrays;
import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;


public class ShivamVote {
	
	static SettingsManager settings = SettingsManager.getInstance();
	static List<String> voteRanks = Arrays.asList("&7Unranked Voter",  "&fIron 1 Voter","&fIron 2 Voter","&fIron 3 Voter","&6Gold 1 Voter","&6Gold 2 Voter","&6Gold 3 Voter", "&bDiamond 1 Voter","&bDiamond 2 Voter","&bDiamond 3 Voter");
	static List<Integer> voteRanksCredits = Arrays.asList(5, 15, 30, 60, 115, 230, 440, 840, 1605);
	
	public static void vote(Player p, int amount) {
		settings.getVotes().set("votecredits." + p.getUniqueId().toString(), getVotes(p) + amount);
		settings.saveVotes();
	}
	public static float getProgressToNextLevel(Player p) {
		int voteLevel = getVoteLevel(p);
		if (voteLevel >= voteRanksCredits.size()) return -1;
		else if (voteLevel == 0) return voteRanksCredits.get(0);
		else return ((float)(getVoteCreditsToNextLevel(p))) / ((float)(voteRanksCredits.get(voteLevel) - voteRanksCredits.get(voteLevel - 1)));
	}
	public static String getVoteRank(Player p) {
		int level = getVoteLevel(p);
		return ChatColor.translateAlternateColorCodes('&', voteRanks.get(level));
	}
	public static int getVoteCreditsToNextLevel(Player p) {
		int voteLevel = getVoteLevel(p);
		if (voteLevel >= voteRanksCredits.size()) return -1;
		else if (voteLevel == 0) return voteRanksCredits.get(0);
		else return voteRanksCredits.get(voteLevel) - getVotes(p);
	}
	public static String getNextVoteRank(Player p) {
		try {
		int level = getVoteLevel(p) + 1;
		return ChatColor.translateAlternateColorCodes('&', voteRanks.get(level));
		} catch (Exception e) {
			return "You are at the max level";
		}
	}
	public static int getVoteLevel(Player p) {
		int votecredits = getVotes(p);
		int count = 0;
		for (int i : voteRanksCredits) if (votecredits >= i) count++;
		return count;
	}
	public static int getVotes(Player p) {
		return settings.getVotes().getInt("votecredits." + p.getUniqueId().toString(), 0);
	}
}
