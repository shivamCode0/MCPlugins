package me.shivamcode.ecoskillshelper.commands;

import java.util.List;
import java.util.stream.Collectors;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.willfp.ecoskills.EcoSkillsPlayerKt;
import com.willfp.ecoskills.skills.Skills;

import me.shivamcode.ecoskillshelper.InvalidFieldException;
import me.shivamcode.ecoskillshelper.UsageException;
import me.shivamcode.ecoskillshelper.Util;

public class SetLevelCommand extends AbstractCommand {

	public SetLevelCommand() {
		super("setlevel", "set skill level for a player", "<player> <skill> <level int>");
	}

	@SuppressWarnings("deprecation")
	@Override
	public void run(CommandSender sender, List<String> args) throws UsageException, InvalidFieldException {
		if (args.size() != 3) throw new UsageException();

		Player p = Util.getPlayer(args.get(0));

		var s = Util.nullCheck(Skills.getByID(args.get(1)), "skill");
		int level = Util.parseInt(args.get(2), "level");

		int xp = Util.getExpForLevel(s, level);
		EcoSkillsPlayerKt.setSkillProgress(p, s, 0);
		EcoSkillsPlayerKt.setSkillLevel(p, s, 0);
		EcoSkillsPlayerKt.giveExactSkillExperience(p, s, xp);

		Util.sendMessage(sender,
				"§aSet §r" + p.getDisplayName() + "§r§a's exp for " + s.name + " to " + xp + " (" + level + "L)");

	}

	@Override
	public List<String> tabComplete(List<String> args) {

		if (args.size() == 1)
			return Util.getPlayerList();
		else if (args.size() == 2) return Skills.values().stream().map(v -> v.getId()).collect(Collectors.toList());

		return null;
	}

}
