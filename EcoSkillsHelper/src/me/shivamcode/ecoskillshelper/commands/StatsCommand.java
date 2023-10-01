package me.shivamcode.ecoskillshelper.commands;

import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.willfp.ecoskills.api.EcoSkillsAPI;
import com.willfp.ecoskills.stats.Stats;

import me.shivamcode.ecoskillshelper.InvalidFieldException;
import me.shivamcode.ecoskillshelper.UsageException;
import me.shivamcode.ecoskillshelper.Util;

public class StatsCommand extends AbstractCommand {

	public StatsCommand() {
		super("stats", "view stats for a player", "<player>");
	}

	@SuppressWarnings("deprecation")
	@Override
	public void run(CommandSender sender, List<String> args) throws UsageException, InvalidFieldException {
		if (args.size() != 1) throw new UsageException();

		var p = Bukkit.getOfflinePlayer(args.get(0));
		if (!(p.hasPlayedBefore())) throw new InvalidFieldException("player");

		Util.sendMessage(sender,
				"§bStats for §r" + (p.isOnline() ? ((Player) p).getDisplayName() : p.getName()) + "§r:");
		var api = EcoSkillsAPI.getInstance();
		for (var s : Stats.values()) Util.sendMessage(sender, "  " + s.name + "§r: " + api.getStatLevel(p, s));

	}

	@Override
	public List<String> tabComplete(List<String> args) {

		if (args.size() == 1) return Util.getPlayerList();

		return null;
	}

}
