package me.shivamCode;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {
	public void onEnable() {
		getConfig().options().copyDefaults(true);
        saveConfig();
        Bukkit.getServer().getPluginManager().registerEvents(this, this);
		getServer().getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override
			public void run() {
				for (Player p : Bukkit.getOnlinePlayers()) {
					p.setPlayerListName(p.getDisplayName());
					getConfig().set("displayname." + p.getUniqueId().toString(), p.getDisplayName());
					saveConfig();
				}
			}
		}, 20, 20); 
	}
	@EventHandler
	public void onPlayerJoin(PlayerJoinEvent e) {
		if (getConfig().contains("displayname." + e.getPlayer().getUniqueId().toString()))
			e.getPlayer().setDisplayName(getConfig().getString("displayname." + e.getPlayer().getUniqueId().toString()));	
	}
    public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
    	if (!(sender.isOp() || sender.hasPermission("displayname.use"))) {
    		sender.sendMessage("§cYou don't have the permission §bddisplayname.use");
    		return false;
    	}
    	if (cmd.getName().equalsIgnoreCase("displaynamehelp")) {
           sender.sendMessage((String[]) Arrays.asList(
        		   "§b----------------------------",
        		   "§aDisplayName v" + getDescription().getVersion(),
        		   "§eHelp: bit.ly/DisplayNamePlugin",
        		   "§eAuthor: shivamCode",
        		   "§b----------------------------"
        		   ).toArray());
        }
    	if (cmd.getName().equalsIgnoreCase("displayname")) {
            if (sender instanceof Player) {
                Player p = (Player) sender;
                try {
                    p.setDisplayName(ChatColor.translateAlternateColorCodes('&', args[0]) + ChatColor.RESET);
                    p.sendMessage("Your display name is now " + p.getDisplayName());
                } catch (Exception e) { p.sendMessage(ChatColor.RED + "Usage: /displayname <displayname>"); }
            } else sender.sendMessage(ChatColor.RED + "Only players can use this command.");
        }
    	if (cmd.getName().equalsIgnoreCase("displaynameplayer")) {
    		if (!(sender.isOp() || sender.hasPermission("displayname.others"))) {
        		sender.sendMessage("§cYou don't have the permission §bddisplayname.others");
        		return false;
        	}
    		try {
    			if (!(args.length == 2)) {
    				sender.sendMessage(ChatColor.RED + "Usage: /displaynameplayer <player> <displayname>");
    				return false;
    			}
    			Player t = Bukkit.getPlayer(args[0]);
                try {
                    t.setDisplayName(ChatColor.translateAlternateColorCodes('&', args[1]) + ChatColor.RESET);
                    t.sendMessage("Your display name is now " + t.getDisplayName());
                    sender.sendMessage( t.getName() + "'s display name is now " + t.getDisplayName());
                } catch (Exception e) { sender.sendMessage(ChatColor.RED + "Usage: /displaynameplayer <player> <displayname>"); }
    		} catch (Exception e) {
    			sender.sendMessage(ChatColor.RED + "Invalid player");
    		}
        }
        if (cmd.getName().equalsIgnoreCase("resetname")) {
            if (sender instanceof Player && args.length == 0) {
            	if (!(sender.isOp() || sender.hasPermission("displayname.use"))) {
            		sender.sendMessage("§cYou don't have the permission §bddisplayname.use");
            		return false;
            	}
                Player p = (Player) sender;
                p.setDisplayName(p.getName());
                p.sendMessage("Your display name is now " + p.getDisplayName());
            } else if (args.length == 1) {
            	if (!(sender.isOp() || sender.hasPermission("displayname.others"))) {
            		sender.sendMessage("§cYou don't have the permission §bddisplayname.others");
            		return false;
            	}
            	try {
        			Player t = Bukkit.getPlayer(args[0]);
                    t.setDisplayName(t.getName());
                    t.sendMessage("Your display name is now " + t.getDisplayName());
                    sender.sendMessage(t.getName() + "'s display name is now " + t.getDisplayName());
        		} catch (Exception e) {
        			sender.sendMessage(ChatColor.RED + "Invalid player");
        		}
            } else sender.sendMessage(ChatColor.RED + "Only players can use this command or specify a player");
        }

        return true;
    }
}