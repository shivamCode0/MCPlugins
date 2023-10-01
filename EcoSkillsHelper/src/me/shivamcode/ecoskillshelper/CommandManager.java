package me.shivamcode.ecoskillshelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import me.shivamcode.ecoskillshelper.commands.AbstractCommand;
import me.shivamcode.ecoskillshelper.commands.RecalcStatsCommand;
import me.shivamcode.ecoskillshelper.commands.SetLevelCommand;
import me.shivamcode.ecoskillshelper.commands.SkillsCommand;
import me.shivamcode.ecoskillshelper.commands.StatsCommand;

public class CommandManager implements CommandExecutor, TabCompleter {
	private ArrayList<AbstractCommand> cmds = new ArrayList<AbstractCommand>();

	public CommandManager() {
		cmds.add(new SkillsCommand());
		cmds.add(new StatsCommand());
		cmds.add(new SetLevelCommand());
		cmds.add(new RecalcStatsCommand());
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (!sender.hasPermission("esh.use")) {
			Util.sendMessage(sender, "§cNo permission!", true);
			return true;
		}
		if (cmd.getName().equalsIgnoreCase("eshelp")) {
			if (args.length == 0) {
				Util.sendMessage(sender, "§6--------------------");
				Util.sendMessage(sender, "§b§lEcoSkillsHelper");
				for (AbstractCommand c : cmds) Util.sendMessage(sender,
						"  §b/eshelp " + c.getName() + " " + c.getArgs() + "§7 - " + c.getDescription());
				Util.sendMessage(sender, "§6--------------------");
				return true;
			}

			ArrayList<String> a = new ArrayList<String>(Arrays.asList(args));
			a.remove(0);

			for (AbstractCommand c : cmds) if (c.getName().equalsIgnoreCase(args[0])) {
				try {
					c.run(sender, new ArrayList<>(a));
				} catch (UsageException e) {
					Util.sendMessage(sender,
							"§cUsage: /eshelp " + c.getName() + " " + c.getArgs() + "§7 - " + c.getDescription(), true);
				} catch (InvalidFieldException e) {
					Util.sendMessage(sender, "§c" + e.getMessage() + "!", true);
				} catch (Exception e) {
					Util.sendMessage(sender, "§cAn error has occurred: " + e.toString(), true);
					e.printStackTrace();
				}
				return true;
			}

			Util.sendMessage(sender, "§cInvalid command!", true);
		}

		return true;
	}

	@Override
	public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {

		if (command.getName().equalsIgnoreCase("eshelp") && sender.hasPermission("esh.use")) {
			if (args.length == 1) return cmds.stream().map(v -> v.getName()).collect(Collectors.toList());
			else if (args.length > 1) {
				var newArgs = new ArrayList<String>(Arrays.asList(args));
				newArgs.remove(0);
				for (AbstractCommand c : cmds) if (c.getName().equalsIgnoreCase(args[0])) {
					var res = c.tabComplete(new ArrayList<String>(newArgs));
					if (res != null) return res;
				}
			}
		}

		return new ArrayList<String>();

	}
}
