package me.shivamcode.blockhack;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class BlockHackMain extends JavaPlugin implements Listener {
	
	private List<Player> blockHackers = new ArrayList<Player>();
	BlockHackMain thisPlugin = this;
	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
//		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
//			@SuppressWarnings("deprecation") @Override public void run() {
//				for (Player p : blockHackers) {					
//					Location l = p.getLocation();
//					l.setY(l.getY() - 1);
//					if (p.getWorld().getBlockAt(l).getType().equals(Material.AIR)) {
//						p.sendBlockChange(l, Material.GLASS, (byte) 0);
//						Bukkit.getScheduler().scheduleSyncDelayedTask(thisPlugin, new Runnable() {
//							@Override
//							public void run() {
//								p.sendBlockChange(l, Material.AIR, (byte) 0);
//							}
//							
//						}, 40);	
//					}
//				}
//			}
//		}, 1, 1);
	}
	@SuppressWarnings("deprecation") @EventHandler
	public void on(PlayerMoveEvent e) {
		Player p = e.getPlayer();
		if (!blockHackers.contains(p)) return;
		Location l = p.getLocation();
		Location pLoc = l;
		l.setY(l.getY() - 1);
//		double deltaY = e.getTo().getY() - pLoc.getY() - 1;
//		p.sendMessage("deltaY: " + deltaY);
//		if (deltaY < -0.5) l.setY(l.getY() - 1);
//		if (deltaY < -1) l.setY(l.getY() - 1);
		if (p.getWorld().getBlockAt(l).getType().equals(Material.AIR)) {
			p.sendBlockChange(l, Material.GLASS, (byte) 0);
			Bukkit.getScheduler().scheduleSyncDelayedTask(thisPlugin, new Runnable() {
				@Override
				public void run() {
					if (p.getLocation().equals(pLoc)) return;
					p.sendBlockChange(l, Material.AIR, (byte) 0);
				}
				
			}, 40);	
		}
	}
    public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
    	
    	if (cmd.getName().equalsIgnoreCase("blockhacktoggle")) {
    		if (!(sender instanceof Player || args.length == 1)) {
    			sender.sendMessage("§cYou are not a player.");
    			return false;
    		}
    		if (!sender.hasPermission("shivam.blockhack")) {
    			sender.sendMessage("§cYou don't have the permission to do that.");
    			return false;
    		}
    		if (args.length == 1) {
    			try {
    				Player t = Bukkit.getPlayer(args[0]);
    				if (blockHackers.contains(t)) {
        				blockHackers.remove(t);
        				sender.sendMessage("§aYou made " + t.getDisplayName() + " §r§adisable BlockHack!");
        				t.sendMessage("§aYou disabled BlockHack!");
        			} else {
        				blockHackers.add(t);
        				sender.sendMessage("§aYou made " + t.getDisplayName() + " §r§aenable BlockHack!");
        				t.sendMessage("§aYou enabled BlockHack!");
        			}
    				return true;
    			} catch (Exception e) {
    				sender.sendMessage("§cThe specified player is invalid");
    				return false;
    			}
    		} else {
    			Player p = (Player) sender; 
    			
    			if (blockHackers.contains(p)) {
    				blockHackers.remove(p);
    				p.sendMessage("§aYou disabled BlockHack!");
    			} else {
    				blockHackers.add(p);
    				p.sendMessage("§aYou enabled BlockHack!");
    			}
    			
    			return true;
    			
    		}
    	}
    	if (cmd.getName().equalsIgnoreCase("blockhackers")) {
    		if (!sender.hasPermission("shivam.blockhack")) {
    			sender.sendMessage("§cYou don't have the permission to do that.");
    			return false;
    		}
    		sender.sendMessage("§aBlockHackers (" + blockHackers.size() + "): " + blockHackers.toString());
    	}
    	
    	return false;
    }
    @EventHandler public void on(PlayerQuitEvent e) {
    	if (blockHackers.contains(e.getPlayer())) blockHackers.remove(e.getPlayer());
    }
    @EventHandler public void on(PlayerKickEvent e) {
    	if (blockHackers.contains(e.getPlayer())) blockHackers.remove(e.getPlayer());
    }
}
