package me.shivamcode.shivamplugin;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Tip {
	
	static List<String> tips = Arrays.asList("&bJoin our discord using the command &d/discord",
			"&6If you actually took some time to read the &d/tip &6menu in the game that you were playing, you would be a master of all the features!",
			"&6If you are stuck or wanting to play something, do &d/menu", "Buy a rank for extra features! /buy", "&3Apply for staff: bit.ly/shivam-mc-staff-apps");
	
	public static List<String> getTips() { return tips; }
    public static void tipAll() { for (Player p : Bukkit.getOnlinePlayers()) tip(p); }
    
    public static void tip(Player p) {
		String worldName = p.getWorld().getName().replaceAll("_nether", "").replaceAll("_the_end", "");
		String header = ChatColor.translateAlternateColorCodes('&', SettingsManager.getInstance().getConfig().getString("worldnames." + worldName, ""));
		p.sendMessage(header + ChatColor.GREEN + "Use /menu to play what you want.");
		p.sendMessage(header + ChatColor.GREEN + "Use /spawn to teleport to the spawn.");
		p.sendMessage(header + ChatColor.GOLD + "Use /tpa to teleport to a friend.");
		p.sendMessage(header + ChatColor.DARK_AQUA + "Use /buy to buy ranks.");
		if (worldName.equalsIgnoreCase("survival1")) {
			p.sendMessage(header + ChatColor.GREEN + "Use /convert and kill mobs to get money");
			p.sendMessage(header + ChatColor.GREEN + "Use /buyxp to buy xp with money.");
			p.sendMessage(header + ChatColor.GREEN + "Use /rtp to teleport to a random location.");
			p.sendMessage(header + ChatColor.GREEN + "Use "+ ChatColor.GOLD + "/sethome" + ChatColor.GREEN + " and " + ChatColor.GOLD + "/home" + ChatColor.GREEN + " to save your location.");
			p.sendMessage(header + ChatColor.GOLD + ChatColor.BOLD + "Features: sites.google.com/view/shivam-mc");
			p.sendMessage(header + ChatColor.GREEN + "When you die, your items go into a chest");
		}
		if (worldName.equalsIgnoreCase("AcidIsland")) {
			p.sendMessage(header + ChatColor.GREEN + "In acidisland, use /is minishop to use the minishop");
			p.sendMessage(header + ChatColor.GREEN + "In acidisland, use /aic to use the control center");
			p.sendMessage(header + ChatColor.GREEN + "In acidisland, use a bucket to turn obsidian into lava");
			p.sendMessage(header + ChatColor.GREEN + "In acidisland, use "+ ChatColor.GOLD + "/bal" + ChatColor.GREEN + " to see your money amount");
		}
		if (worldName.equalsIgnoreCase("pvp1")) {
			p.sendMessage(header + ChatColor.GREEN + "In PVP, use /pvpshop to use the PVP Shop");
			p.sendMessage(header + ChatColor.GREEN + "In PVP, use "+ ChatColor.GOLD + "/bal" + ChatColor.GREEN + " to see your money amount");
			p.sendMessage(header + ChatColor.GREEN + "In PVP, you can get items from killing zombies");
			p.sendMessage(header + ChatColor.GREEN + "In PVP, blocks last 8 seconds");
			p.sendMessage(header + ChatColor.YELLOW + ChatColor.BOLD + "IMPORTANT: " + ChatColor.RESET + ChatColor.GREEN + "In PVP, you can use /pvpspawn to go back up");
			p.sendMessage(header + ChatColor.GREEN + ChatColor.BOLD + "In PVP, you get a small amount of health by hitting the mobs");
			p.sendMessage(header + ChatColor.RED + ChatColor.BOLD + "In PVP, you lose 38% of your money when you die!");
		}
    }
    public static void tipAll(String s) {
    	for (Player p : Bukkit.getOnlinePlayers()) tip (p, s);
    }
    public static void tip(Player p, String s) {
    	String s2 = "&c&l> &a&l> &b&l> &r" + s + "&r &b&l< &a&l< &c&l<";
    	p.sendMessage(ChatColor.translateAlternateColorCodes('&', s2));
    }
    public static void tip(Player p, int i) {
    	tip(p, tips.get(i));
    }
}
