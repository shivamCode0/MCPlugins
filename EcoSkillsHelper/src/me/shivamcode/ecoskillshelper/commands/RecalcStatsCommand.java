package me.shivamcode.ecoskillshelper.commands;

import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.willfp.ecoskills.EcoSkillsPlayerKt;
import com.willfp.ecoskills.effects.Effects;
import com.willfp.ecoskills.skills.Skills;
import com.willfp.ecoskills.stats.Stats;

import me.shivamcode.ecoskillshelper.InvalidFieldException;
import me.shivamcode.ecoskillshelper.UsageException;
import me.shivamcode.ecoskillshelper.Util;

public class RecalcStatsCommand extends AbstractCommand {

	public RecalcStatsCommand() {
		super("recalcstats", "recalculate stats based on skills", "<player>");
	}

	@SuppressWarnings("deprecation")
	@Override
	public void run(CommandSender sender, List<String> args) throws UsageException, InvalidFieldException {
		if (args.size() != 1) throw new UsageException();

		if (args.get(0).equals("*")) {
			for (var p : Bukkit.getOnlinePlayers()) recalc(p);
			Util.sendMessage(sender, "§aRecalculated stats and effects for all online players!");
			return;
		}

		Player p = Util.getPlayer(args.get(0));
		recalc(p);
		Util.sendMessage(sender, "§aRecalculated stats and effects for §r" + p.getDisplayName());
	}

	@Override
	public List<String> tabComplete(List<String> args) {
		if (args.size() == 1) return Util.getPlayerList(true);

		return null;
	}

	private void recalc(Player p) {
		for (var s : Stats.values()) EcoSkillsPlayerKt.setStatLevel(p, s, 0);
		for (var e : Effects.values()) EcoSkillsPlayerKt.setEffectLevel(p, e, 0);
		for (var s : Skills.values()) {
			int level = EcoSkillsPlayerKt.getSkillLevel(p, s);
			int xp = s.getXpRequirements().stream().mapToInt(Integer::intValue).limit(level).sum();
			var progress = EcoSkillsPlayerKt.getSkillProgress(p, s);
			EcoSkillsPlayerKt.setSkillProgress(p, s, 0);
			EcoSkillsPlayerKt.setSkillLevel(p, s, 0);
			EcoSkillsPlayerKt.giveExactSkillExperience(p, s, xp + progress);
		}
	}

}
