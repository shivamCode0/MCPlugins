package me.shivamcode.ecoskillshelper.commands;

import java.util.List;
import java.util.stream.Collectors;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.willfp.ecoskills.api.EcoSkillsAPI;
import com.willfp.ecoskills.skills.Skills;

import me.shivamcode.ecoskillshelper.InvalidFieldException;
import me.shivamcode.ecoskillshelper.UsageException;
import me.shivamcode.ecoskillshelper.Util;

public class SkillsCommand extends AbstractCommand {

	public SkillsCommand() {
		super("skills", "view skills for a player", "<player>");
	}

	@SuppressWarnings("deprecation")
	@Override
	public void run(CommandSender sender, List<String> args) throws UsageException, InvalidFieldException {
		if (args.size() != 1) throw new UsageException();

		var p = Bukkit.getOfflinePlayerIfCached(args.get(0));
		if (p == null) throw new InvalidFieldException("player");
		if (!(p.hasPlayedBefore())) throw new InvalidFieldException("player");

		Util.sendMessage(sender,
				"§bSkills for §r" + (p.isOnline() ? ((Player) p).getDisplayName() : p.getName()) + "§r:");
		var api = EcoSkillsAPI.getInstance();
		for (var s : Skills.values()) {
			int level = api.getSkillLevel(p, s) + 1;
			int expTotal = api.getSkillProgressRequired(p, s);
			int expReq = (int) (api.getSkillProgressToNextLevel(p, s) * expTotal);
//				int expTotal = s.getXpRequirements().get(level);
//				api.getskill
			Util.sendMessage(sender, "  §b" + s.levelName + "§r: " + level + " §3[" + (expReq) + "/" + expTotal + "]");

		}
	}

	@Override
	public List<String> tabComplete(List<String> args) {

		if (args.size() == 1)
			return Bukkit.getOnlinePlayers().stream().map(v -> v.getName()).collect(Collectors.toList());

		return null;
	}

}
