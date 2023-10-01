package me.shivamcode.deaths;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class Main extends JavaPlugin implements Listener {

	private SettingsManager sm;
	private Util u;

	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this, "playerdata");
		u = Util.getInstance();
		u.setup(this);
		Bukkit.getLogger().info("Enabled Deaths");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

		// Small check to make sure that PlaceholderAPI is installed
		if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) new SomeExpansion(this).register();

	}

	@EventHandler
	public void on(PlayerDeathEvent e) {
		var p = e.getEntity();
		var cause = p.getLastDamageCause().getCause();
		String causeID = cause.toString().toLowerCase();

		new BukkitRunnable() {

			@Override
			public void run() {
				p.sendMessage(
						"§b[§6Server §b-> §6me§b] §rIt seems like you died. Use this secret command, /back, to go back to your death location.");

			}
		}.runTaskLater(this, 20 * 5);

		Bukkit.getLogger().info("Player '" + p.getName() + "' died from '" + causeID + "' at location '"
				+ p.getLocation().toString() + "'");

		var map = new HashMap<String, Integer>(u.getPlayerMap(p));

		map.put(causeID, map.getOrDefault(causeID, 0) + 1);
//		sm.get("playerdata").getConfigurationSection("player-deaths").set(p.
		sm.get("playerdata").getConfigurationSection("player-deaths").set(p.getUniqueId().toString(), map);
		sm.save("playerdata");
		sm.reload("playerdata");
	}

	public boolean onCommand(CommandSender s, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("deaths")) {
			if (args.length == 0) {
				if (s instanceof Player) u.sendDeathInfo(s, (Player) s);
				else s.sendMessage("§cUsage: /deaths <player>");

			} else if (args.length == 1) {
				if (!s.hasPermission("deaths.others")) {
					if (s instanceof Player) u.sendDeathInfo(s, (Player) s);
					else s.sendMessage("§cYou don't have permission to view other players' deaths.");
				} else {
					Player p = null;
					try {
						p = Bukkit.getPlayer(args[0]);
					} catch (Exception e) {
						s.sendMessage("§cThat player could not be found.");
					}
					if (p != null) u.sendDeathInfo(s, p);
					else s.sendMessage("§cThat player could not be found.");
				}
			} else if (args.length > 1) s.sendMessage("§cUsage: /deaths <player>");
		}
		return true;
	}

}
