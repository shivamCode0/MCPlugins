package me.shivamcode.chataifixer;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public String version = "0.0.0";
	private SettingsManager sm;

	@Override
	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this);
		version = getDescription().getVersion();
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void on(AsyncPlayerChatEvent e) {
		try {
			e.setMessage(Util.fix(e.getMessage()));
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			e.getPlayer().sendMessage("§cError");
		}

	}

}