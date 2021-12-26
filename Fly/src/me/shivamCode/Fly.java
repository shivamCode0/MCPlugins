package me.shivamCode;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class Fly extends JavaPlugin{
	public void onEnable() {
		Bukkit.getServer().getLogger().info("Fly plugin is starting! Use /fly [player] to use!");
		Bukkit.getServer().broadcastMessage("Fly plugin is enabling!");

	} public void onDisable() {
	Bukkit.getServer().broadcastMessage("Fly plugin is disabling!");
	}
	
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		
		if (cmd.getName().equalsIgnoreCase("fly")) {
			if (args.length > 1) {
				sender.sendMessage(ChatColor.RED + "Usage: /fly [player]");
				
			} else if ((!(sender instanceof Player)) && ((args.length == 0))) {
				sender.sendMessage("Console has to specify a player!" + ChatColor.RED + "Usage: /fly <player>");
			} else {
				
				try {
					
					if (args.length == 0) {
						Player p = (Player) sender;
						p.setAllowFlight(!p.getAllowFlight());
						p.sendMessage(ChatColor.GREEN + "Your ability to fly is set to " + p.getAllowFlight());
					} else if (args.length == 1) {
						Player t = Bukkit.getServer().getPlayer(args[0]);
						t.setAllowFlight(!t.getAllowFlight());
						sender.sendMessage(ChatColor.GREEN + t.getName() +"'s ability to fly is set to " + t.getAllowFlight());
					}
				} catch(Exception e) {
					sender.sendMessage(ChatColor.RED + "Could not find player!");
					sender.sendMessage(ChatColor.RED + "Usage: /fly");
					sender.sendMessage(ChatColor.RED + "Usage: /fly [player]");
					
					
				}
				
			}	
		}
		return true;}
}
