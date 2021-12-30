package me.shivamCode.chat;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatTest extends JavaPlugin implements Listener {

	String c1 = "#ff3639";
	String c2 = "#00ffae";

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

}
