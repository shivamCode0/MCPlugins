package me.shivamcode.reloadplugin;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	List<String> plNames = new ArrayList<String>();

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("reload")) {
			if (!sender.hasPermission("reloadplugin.user"))
				sender.sendMessage("§cYou don't have permission.");

			else if (args.length != 1) sender.sendMessage("§cUsage: /reload <plugin>");

		}
		return true;
	}

}