package me.shivamcode.ecoskillshelper;

import org.bukkit.Bukkit;
import org.bukkit.command.TabCompleter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener, TabCompleter {

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

		CommandManager cm = new CommandManager();
		getCommand("eshelp").setExecutor(cm);
		getCommand("eshelp").setTabCompleter(cm);
	}
}
