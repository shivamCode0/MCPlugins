package me.shivamCode.plugin;

import java.util.Arrays;
import java.util.Collection;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	BossBar b;
	public void onEnable() {
		Bukkit.getPluginManager().registerEvents(this, this);
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override public void run() {
				Collection<? extends Player> onlinePlayers = Bukkit.getOnlinePlayers();
				if (onlinePlayers.size() == 0) return;
				try { b.removeAll(); } catch (Exception e) {}
				b = Bukkit.createBossBar("§aYou are playing on §ecade.webiq.me", BarColor.BLUE, BarStyle.SEGMENTED_20, new BarFlag[0]);
				for (Player p : onlinePlayers) {
					p.setPlayerListName(p.getDisplayName());
					p.setPlayerListHeader("§aYou are playing on §ecade.webiq.me");
					p.setPlayerListFooter("§bThis server was coded by Shivam.");
					b.addPlayer(p);
				};
			}
		}, 20, 20);
	}
	public void onDisable() {
		try { b.removeAll(); } catch (Exception e) { Bukkit.getLogger().warning(e.getMessage()); }
	}
	@EventHandler(priority = EventPriority.HIGH)
	public void on(PlayerDeathEvent e) {
		Player p = e.getEntity();
		String deathMessage = e.getDeathMessage();
		deathMessage = deathMessage.replace(p.getName(), p.getDisplayName());
		if (p.getKiller() != null) deathMessage = deathMessage.replace(p.getKiller().getName(), p.getKiller().getDisplayName());
		e.setDeathMessage(deathMessage);
	}
	@EventHandler public void on(PlayerCommandPreprocessEvent e) {
		Player p = e.getPlayer();
		String cmd1 = e.getMessage().trim().substring(1).split(" ")[0];
		String cmd = cmd1.replace("bukkit:", "");
		
		String s1 = e.getMessage().trim();
		while (s1.contains("  ")) s1 = s1.replaceAll("  ", " ");
		String[] stringArray = s1.split(" ");
		String[] args = Arrays.copyOfRange(stringArray, 1, stringArray.length);
		if (!p.isOp()) {
			if (cmd1.contains(":")) {
				e.setCancelled(true);
//				p.sendMessage("");
			} else {	
				for (String s : Arrays.asList("about", "pl", "plugins", "ver", "version", "bukkit")) {
					if (cmd.equalsIgnoreCase(s)) {
						e.setCancelled(true);
						p.sendMessage("§cYou can't use that command here.");
						break;
					}
				}
				if (cmd.equalsIgnoreCase("op")) {
					if (args.length == 1) p.sendMessage("Opped " + args[1]);
					else p.sendMessage("§cUsage: /op <player>");
					e.setCancelled(true);
				}
			}
			
		}
	}
}
