package me.shivamCode.world;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class WorldTest extends JavaPlugin implements Listener {

	public boolean enabled = true;

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("wtest")) {

			if (args.length != 1)
				sender.sendMessage("§cUsage: /wtest <worldname>");
			else {
				try {
					World w = Bukkit.createWorld(new WorldCreator(args[0]));
					Bukkit.getServer().getWorlds().add(w);
				} catch (Exception e) {
					e.printStackTrace();
					sender.sendMessage("§cError: " + e.toString());
				}
			}
		}

		return true;
	}

}
