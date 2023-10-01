package me.shivamcode.shivamtest;

import org.bukkit.Bukkit;
import org.bukkit.command.TabCompleter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener, TabCompleter {

	public static String COMMAND_NAME = "shivamtest";

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		Bukkit.getServer().getPluginManager().registerEvents(new ShivamMisc(this), this);

		CommandManager cm = new CommandManager();
		getCommand(COMMAND_NAME).setExecutor(cm);
		getCommand(COMMAND_NAME).setTabCompleter(cm);
	}
}
