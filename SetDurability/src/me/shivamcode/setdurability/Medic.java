package me.shivamcode.setdurability;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Medic extends JavaPlugin implements Listener {

	public void onEnable() {
	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (!(sender instanceof Player)) sender.sendMessage("§cYou aren't a player.");
		Player p = (Player) sender;
		if (cmd.getName().equalsIgnoreCase("setdurability")) {
			try {

			} catch (Exception e) {
				p.sendMessage("§c" + e.toString());
			}
		}
		return true;
	}
}