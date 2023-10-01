package me.shivamcode.ecoskillshelper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.willfp.ecoskills.skills.Skill;

public class Util {
	public static int getExpForLevel(Skill s, int level) {
		return s.getXpRequirements().stream().mapToInt(Integer::intValue).limit(level).sum();
	}

	public static List<String> getPlayerList(boolean addStar) {
		var l = Bukkit.getOnlinePlayers().stream().map(v -> v.getName()).collect(Collectors.toList());
		if (addStar) l.add("*");
		return new ArrayList<>(l);
	}

	public static List<String> getPlayerList() {
		return getPlayerList(false);
	}

	public static Player getPlayer(String s) throws InvalidFieldException {
		Player p = Bukkit.getPlayer(s);
		if (p == null) throw new InvalidFieldException("player");
		return p;
	}

	public static void sendMessage(CommandSender s, String s2, boolean prefix) {
		if (!prefix) sendMessage(s, s2);
		else s.sendMessage("§bEcoSkillsHelper §8» §r" + s2);
	}

	public static void sendMessage(CommandSender s, String s2) {
		s.sendMessage(s2);
	}

	public static int parseInt(String s, String fieldName) throws InvalidFieldException {
		try {
			return Integer.parseInt(s);
		} catch (NumberFormatException e) {
			throw new InvalidFieldException(fieldName);
		}
	}

	public static <T> T nullCheck(T t, String fieldName) throws InvalidFieldException {
		if (t == null) throw new InvalidFieldException(fieldName);
		else return t;
	}
}
