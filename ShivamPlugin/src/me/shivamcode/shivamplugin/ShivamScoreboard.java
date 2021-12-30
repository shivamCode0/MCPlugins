package me.shivamcode.shivamplugin;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import de.myzelyam.api.vanish.VanishAPI;

public class ShivamScoreboard {
	
	SettingsManager settings = SettingsManager.getInstance();
	ShivamPlugin plugin;
	
	String heart;
	
	Scoreboard pvpBoard;
	Objective pvpObj;
	Objective healtho;
	
	Scoreboard sb;
	Objective sbo;
	
	List<String> prefixes = Arrays.asList("&c[SHIVAM] ", "&9[PRO] ", "&a[VIP] ", "&d", "&b[ADMIN] ", "&c[ADMIN] ", "&c(SHIVAM) ", "&9(PRO) ", "&a(VIP) ", "&d", "&b(ADMIN) ", "&c(ADMIN) ", "&e(STAFF) ");
	
	boolean toggled = false;
	public ShivamScoreboard(ShivamPlugin instance) {
		this.plugin = instance;
		heart = settings.getConfig().getString("heart", "HP");
		
        Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask(plugin, new Runnable() { @Override public void run() {
	    	sb = Bukkit.getScoreboardManager().getNewScoreboard();
	    	try { sbo = sb.registerNewObjective("board", "dummy"); }
	    	catch (Exception e) { sbo = sb.getObjective("board"); }
	    	sbo.setDisplaySlot(DisplaySlot.SIDEBAR);
	    	String pf1 = "" +  (toggled ? ChatColor.RED : ChatColor.WHITE);
	    	String pf2 = "" +  (toggled ? ChatColor.WHITE : ChatColor.RED);
	    	sbo.setDisplayName(pf1 + "mc.shivam.pro");
	    	
	    	Date d = new Date();
	    	String time = (new SimpleDateFormat("h:m a")).format(d);
	    	String date = (new SimpleDateFormat("MMM d, yyyy")).format(d);
	    	
	    	sbo.getScore(pf2 + "------------------------").setScore(11);
	    	sbo.getScore(" ").setScore(10);
	    	sbo.getScore(pf1 + "Time:").setScore(9);
	    	sbo.getScore(pf2 + time).setScore(8);
	    	sbo.getScore("  ").setScore(7);
	    	sbo.getScore(pf1 + "Date:").setScore(6);
	    	sbo.getScore(pf2 + date).setScore(5);
	    	sbo.getScore("   ").setScore(4);
	    	sbo.getScore(pf1 + "Voting").setScore(3);
	    	sbo.getScore(pf2 + "Use /vote to level up!").setScore(2);
	    	sbo.getScore("    ").setScore(-8);
	    	sbo.getScore(pf1 + "------------------------ ").setScore(-9);
	    	toggled = !toggled;
	    	for (Player p : Bukkit.getOnlinePlayers()) {
	    		if (settings.getConfig().getStringList("healthworlds.pvp").contains(p.getWorld().getName())) {
	    			pvpBoard = Bukkit.getScoreboardManager().getNewScoreboard();
	    			pvpObj = pvpBoard.registerNewObjective("pvp", "dummy");
	    			pvpObj.setDisplaySlot(DisplaySlot.SIDEBAR);
	    			pvpObj.setDisplayName("" + ChatColor.AQUA + ChatColor.BOLD + "Player Info");
	    			pvpObj.getScore("").setScore(4);
	    			pvpObj.getScore(" ").setScore(2);
	    			pvpObj.getScore("" + ChatColor.AQUA + ChatColor.BOLD + "Player Kills").setScore(1);
	    			boolean isinv = false;
	    			if (plugin.useSuperVanish) isinv = VanishAPI.isInvisible(p);
	    			if (!isinv) {
	    				Score score =  pvpObj.getScore(ChatColor.stripColor(p.getDisplayName() + "'s Health: ") + ChatColor.RED + Math.round(p.getHealth()) + heart);
	    				score.setScore(5);
	    				Score balScore = pvpObj.getScore(ChatColor.stripColor(ChatColor.GOLD + p.getDisplayName() + "'s Money: ") + ChatColor.GOLD + Math.round(ShivamPlugin.getEconomy().getBalance(p)));
	    				balScore.setScore(3);
	    				Score kills = pvpObj.getScore(ChatColor.stripColor(ChatColor.GOLD + p.getDisplayName() + ": ") + ChatColor.GOLD + settings.getData().getInt("pvpkills." + p.getUniqueId().toString(), 0));
	    				kills.setScore(0);
	    			}
	    			Team t;
	        		try { t = pvpBoard.registerNewTeam(p.getName()); } catch (Exception e) { t = pvpBoard.getTeam(p.getName()); }
	        		String prefix = ChatColor.translateAlternateColorCodes('&', "&7");
	        		for (String s : prefixes) {
	        			s = ChatColor.translateAlternateColorCodes('&', s);
	        			if (p.getDisplayName().toLowerCase().contains(s.toLowerCase())) prefix = s;
	        		}
	        		t.setPrefix(prefix);
	        		t.addPlayer(p);
	        		p.setScoreboard(pvpBoard);
	    		} else {
	    			Team t;
	    			try { t = sb.registerNewTeam(p.getName()); }
	    			catch (Exception e) { t = sb.getTeam(p.getName()); }
	        		String prefix = ChatColor.translateAlternateColorCodes('&', "&7");
	        		for (String s : prefixes) {
	        			s = ChatColor.translateAlternateColorCodes('&', s);
	        			if (p.getDisplayName().toLowerCase().contains(s.toLowerCase())) prefix = s;
	        		}
	        		t.setPrefix(prefix);
	        		t.addPlayer(p);
	        		
	        		
	        		
	        		p.setScoreboard(sb);
	        		
	        		
	    		}
	    	}
//	    	for (Player p : Bukkit.getOnlinePlayers()) if (!settings.getConfig().getStringList("healthworlds.pvp").contains(p.getWorld().getName())) {
//	    		p.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
//	    		Objective playerobj;
//	    		try {
//	    			playerobj = sb.registerNewObjective(p.getName(), "dummy");
//	    			playerobj.setDisplaySlot(DisplaySlot.SIDEBAR);
////	    			sb.getObjective(p.getName()).unregister();
////	    			Bukkit.getLogger().info("1: " + playerobj);
////	    			playerobj = sb.registerNewObjective(p.getName(), "dummy");
//	    		} catch (Exception e) {
////	    			p.sendMessage(e.toString());
////	    			sb.getObjective(p.getName()).unregister();
////	    			playerobj = sb.registerNewObjective(p.getName(), "dummy");
//////	    			playerobj = sb.registerNewObjective(p.getName(), "dummy");
//////	    			playerobj.unregister();
//////	    			playerobj = sb.registerNewObjective(p.getName(), "dummy");
////////	    			Bukkit.getLogger().info(e.toString());
//	    			playerobj = sb.getObjective(p.getName());
//	    			playerobj.setDisplaySlot(DisplaySlot.SIDEBAR);
//////	    			Bukkit.getLogger().info("2: " + playerobj);
//////	    			playerobj.unregister();
//////	    			playerobj = sb.registerNewObjective(p.getName(), "dummy");
//	    		}
//	    		Bukkit.getLogger().info(p.getName());
//	    		playerobj.setDisplaySlot(DisplaySlot.SIDEBAR);
//	    		playerobj.setDisplayName(ChatColor.RED + "mc.shivam.pro");
//	    		playerobj.getScore("------------------------").setScore(11);
//	    		playerobj.getScore(" ").setScore(10);
//	    		playerobj.getScore(ChatColor.RED + "Time:").setScore(9);
//	    		playerobj.getScore("4pm" + p.getDisplayName()).setScore(8);
//	    		playerobj.getScore("  ").setScore(7);
//	    		playerobj.getScore(ChatColor.RED + "Next vote level in:").setScore(6);
//	    		playerobj.getScore("-1 Votes").setScore(5);
//	    		playerobj.getScore("   ").setScore(4);
////	    		p.sendMessage(p.getDisplayName());
//	    		playerobj.getScore(" ------------------------").setScore(-9);
//	    		p.setScoreboard(sb);
////	    		playerobj.unregister();
//	    	}
        }}, 20, 20);
	}
}