package me.shivamcode.shivamplugin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ShivamSpawn extends JavaPlugin {
	
	public void onEnable() {
		getConfig().options().copyDefaults(true);
        saveConfig();
	}
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (!(sender instanceof Player)) { sender.sendMessage("Only players can use this!"); return false; }
		Player p = ((Player) sender);
		if (cmd.getName().equalsIgnoreCase("spawn")) {
			if (getConfig().contains("spawn.x")) {
				p.sendMessage("§bYou will be teleported to spawn in 1 second!");
				Bukkit.getScheduler().runTaskLater(this, new Runnable() {
					@Override public void run() {
						p.teleport(new Location(Bukkit.getWorld(getConfig().getString("spawn.w")), getConfig().getDouble("spawn.x"), getConfig().getDouble("spawn.y"), getConfig().getDouble("spawn.z")), TeleportCause.COMMAND);
					}
				}, 20);
			} else p.teleport(p.getWorld().getSpawnLocation());
		} else if (cmd.getName().equalsIgnoreCase("setspawn")) {
			if (!sender.isOp()) { sender.sendMessage("You are not permitted to do this!"); return false; }
				p.sendMessage("§bYou set the spawn!");
				getConfig().set("spawn.w", p.getWorld().getName());
				getConfig().set("spawn.x", ((double) p.getLocation().getBlockX()) + 0.5);
				getConfig().set("spawn.y", ((double) p.getLocation().getBlockY()) + 0.5);
				getConfig().set("spawn.z", ((double) p.getLocation().getBlockZ()) + 0.5);
				saveConfig();
		} else if (cmd.getName().equalsIgnoreCase("alleffects")) {
			if (!sender.hasPermission("shivam.alle")) { sender.sendMessage("You are not permitted to do this!"); return false; }
			p.sendMessage("§bYou set the spawn!");
			for (Player t : Bukkit.getOnlinePlayers()) for (PotionEffectType pet : PotionEffectType.values()) t.addPotionEffect(new PotionEffect(pet, 60, 1, true, true));
		}
		else if (cmd.getName().equalsIgnoreCase("firework")) {
            if (sender instanceof Player) {
                if (p.hasPermission("shivam.firework")) {
                    Firework fw = (Firework) p.getWorld().spawnEntity(p.getLocation(), EntityType.FIREWORK);
                    FireworkMeta fwm = fw.getFireworkMeta();
                    fwm.setPower(1);
                    fw.setFireworkMeta(fwm);
                    p.sendMessage("Launched!");
                } else p.sendMessage("§8[§aServer§8] §7You can't use /fw. To bypass this limit, you must buy a rank. (§b/buy§7)");
            }
        } 
		return true;
	}
}