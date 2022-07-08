package me.shivamcode.viewdist;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("setviewdistance")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("§cYou must be a player to use this!");
				return true;
			}

			Player p = (Player) sender;
			if (!p.hasPermission("viewdist.set")) {
				sender.sendMessage("§cYou don't have permission!");
				return true;
			}
			if (args.length == 1) {
				try {
					int amt = Integer.parseInt(args[0]);
					p.setViewDistance(amt);
					p.sendMessage("§aSet view distance to §e" + amt);
				} catch (NumberFormatException e) {
					p.sendMessage("§cThe amount must be an integer.");
				}
			} else sender.sendMessage("§cUsage: /setviewdistance <int>");
		} else if (cmd.getName().equalsIgnoreCase("updateviewdistance")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("§cYou must be a player to use this!");
				return true;
			}

			Player p = (Player) sender;
			if (!p.hasPermission("viewdist.set")) {
				sender.sendMessage("§cYou don't have permission!");
				return true;
			}
			int amt = p.getClientViewDistance();
			p.setViewDistance(amt);
			p.sendMessage("§aSet view distance to §e" + amt);

		}
		return true;
	}

}