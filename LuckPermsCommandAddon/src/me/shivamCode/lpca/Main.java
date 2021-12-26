package me.shivamCode.lpca;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("rankset")) {
			if (args.length == 2) Bukkit.dispatchCommand(sender, "lp user " + args[0] + " parent set " + args[1]);
			else sender.sendMessage("Usage: /rankset <player> <rank>");
		}
		if (cmd.getName().equalsIgnoreCase("rankadd")) {
			if (args.length == 2) Bukkit.dispatchCommand(sender, "lp user " + args[0] + " parent add " + args[1]);
			else sender.sendMessage("Usage: /rankadd <player> <rank>");
		}
		if (cmd.getName().equalsIgnoreCase("rankremove")) {
			if (args.length == 2) Bukkit.dispatchCommand(sender, "lp user " + args[0] + " parent remove " + args[1]);
			else sender.sendMessage("Usage: /rankremove <player> <rank>");
		}
//		if (cmd.getName().equalsIgnoreCase("ping")) {
//			if (!sender.isOp()) sender.sendMessage("Pong!");
//			else {
//				if (args.length == 1) {
//					try {
//						Player t = Bukkit.getPlayer(args[0]);
//						sender.sendMessage("§a" + t.getDisplayName() + "§a's ping is " + ((CraftPlayer) t).getHandle().ping + " ms");
//					}
//					catch (Exception e) { sender.sendMessage("§cInvalid player!"); }
//				}
//				else sender.sendMessage("Usage: /ping <player>");
//			}
//		}
		return true;
	}
}
