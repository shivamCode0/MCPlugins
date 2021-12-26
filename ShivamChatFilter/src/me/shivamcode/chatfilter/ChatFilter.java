package me.shivamcode.chatfilter;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatFilter extends JavaPlugin implements Listener {
	
	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		getConfig().options().copyDefaults(true);
		saveConfig();
	}
	@EventHandler
	public void onPlayerChat(AsyncPlayerChatEvent e) {
    	Player p = e.getPlayer();
        for (String blockedWord: getConfig().getStringList("blockedwords")) {
            if (e.getMessage().replaceAll(" ", "").toLowerCase().indexOf(blockedWord.toLowerCase()) != -1) {
            	p.sendMessage("§cYour message was cancelled because it contained the text '" + blockedWord.toLowerCase() + "'.");
            	p.sendMessage("§cPlease keep the server a friendly place to be.");
                Bukkit.getLogger().info("§c" + e.getPlayer().getName() + "'s message was cancelled because it contained the text '" + blockedWord.toLowerCase() + "'.");
                e.setCancelled(true);
                break;
            }
        }
    }
	@EventHandler public void on(PlayerCommandPreprocessEvent e) {
		if (e.getPlayer().isOp()) return;
		
		if (e.getMessage().trim().substring(1).split(" ")[0].contains(":")) e.setCancelled(true);
	}
}
