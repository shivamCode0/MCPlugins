package me.shivamCode.emergencyantilag;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.java.JavaPlugin;

import net.minecraft.server.MinecraftServer;

public class EmergencyAntiLag extends JavaPlugin implements Listener {

	public boolean enabled = true;

	public double getTPS() {
		MinecraftServer c = MinecraftServer.getServer();
//		c.close();
		return c.recentTps[0];
	}

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask(this, new Lag(), 100L, 1L);
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void explode(EntityExplodeEvent e) {
		if (getTPS() < 16.00) {
			e.setCancelled(true);
			for (Block b : e.blockList()) {
//				if (b.getType().equals(Material.TNT))
				b.setType(Material.AIR);
			}
			for (World w : Bukkit.getWorlds()) {
				for (Entity e1 : w.getEntities()) {
					if (e1.getType().equals(EntityType.PRIMED_TNT)) e1.remove();
				}
			}
			// Bukkit.getLogger().info("TPS was below 16, explosion cancelled!");
		} // else Bukkit.getLogger().info("TPS was above 16, explosion NOT cancelled!");
	}

//	@EventHandler(priority = EventPriority.HIGHEST)
//	public void on(ExplosionPrimeEvent e) {
//		if (getTPS() < 19.00) {
//			e.setCancelled(true);
//			e.getEntity().remove();
//			
//			Bukkit.getLogger().info("TPS was below 19, prime event cancelled!");
//		} else Bukkit.getLogger().info("TPS was above 19, prime event cancelled!");
//	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("eal")) {
			if (args.length == 1 && args[0].equals("tps")) {
				sender.sendMessage("§bCurrent TPS: §6" + getTPS());
			} else {
				enabled = !enabled;
				sender.sendMessage("§aEmergencyAntiLag enabled = " + enabled);
			}
		}
		return true;
	}

}
