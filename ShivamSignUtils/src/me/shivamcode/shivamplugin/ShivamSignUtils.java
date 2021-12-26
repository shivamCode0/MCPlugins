package me.shivamcode.shivamplugin;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ShivamSignUtils extends JavaPlugin implements Listener {
	
	public void onEnable() {
		Bukkit.getPluginManager().registerEvents(this, this);
		getConfig().options().copyDefaults(true);
        saveConfig();
	}
	@EventHandler public void on(SignChangeEvent e) {
		Player p = e.getPlayer();
		if (p.isOp() || p.hasPermission("shivam.signcolors")) {
			int i = 0;
			for (String s : e.getLines()) {
				e.setLine(i, ChatColor.translateAlternateColorCodes('&', s));
				i++;
			}
		}
	}
//	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
//		if (!(sender instanceof Player)) { sender.sendMessage("Only players can use this!"); return false; }
//		Player p = ((Player) sender);
//		if (cmd.getName().equalsIgnoreCase("setline")) {
//			if (!sender.isOp()) { sender.sendMessage("You are not permitted to do this!"); return false; }
//			Block b = p.getTargetBlock(new HashSet<Material>(Arrays.asList(Material.ACACIA_SIGN, Material.ACACIA_WALL_SIGN, Material.BIRCH_SIGN)), 30);
//			if (b != null) {
//				p.sendMessage("§bYou set the line!");
//				
//			}
//		}
//		return true;
//	}
}
