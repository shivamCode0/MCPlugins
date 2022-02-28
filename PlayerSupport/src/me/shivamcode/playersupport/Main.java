package me.shivamcode.playersupport;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerExpChangeEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public String version = "0.0.0";

	private SettingsManager sm;

	@Override
	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this);
		version = getDescription().getVersion();
//		getConfig().options().copyDefaults(true);
//		saveDefaultConfig();
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void on(EntityDamageEvent e) {
		if (!(e.getEntity() instanceof Player)) return;
		Player p = (Player) e.getEntity();
		e.setDamage(e.getDamage() / Util.getMultiplier(p));
	}

	@EventHandler
	public void on(FoodLevelChangeEvent e) {
		if (!(e.getEntity() instanceof Player)) return;
		Player p = (Player) e.getEntity();

		int oldFoodLevel = p.getFoodLevel();
		int newFoodLevel = e.getFoodLevel();

		if (oldFoodLevel > newFoodLevel) {
			if (Math.random() > (1d / Util.getMultiplier(p))) e.setCancelled(true);
		}
	}

	@EventHandler
	public void on(PlayerExpChangeEvent e) {
		Player p = e.getPlayer();
		e.setAmount((int) Math.round(e.getAmount() * Util.getMultiplier(p)));
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("setmultiplier")) {
			if (args.length == 2) {
				try {
					Player t = Bukkit.getPlayer(args[0]);
					double d = Double.parseDouble(args[1]);
					Util.setMultiplier(t, d);
					sender.sendMessage("§aSet " + t.getDisplayName() + "§r§a's multiplier to " + d);
				} catch (Exception e) {
					sender.sendMessage("§cError: " + e.toString());
				}
			} else sender.sendMessage("§cUsage: /setmultiplier <player> <multiplier>");
			return true;
		} else if (cmd.getName().equalsIgnoreCase("getmultiplier")) {
			if (args.length == 1) {
				try {
					Player t = Bukkit.getPlayer(args[0]);
					sender.sendMessage("§a" + t.getDisplayName() + "§r§a's multiplier: " + Util.getMultiplier(t));
				} catch (Exception e) {
					sender.sendMessage("§cError: " + e.toString());
				}
			} else sender.sendMessage("§cUsage: /getmultiplier <player>");
		}
		return true;
	}
}