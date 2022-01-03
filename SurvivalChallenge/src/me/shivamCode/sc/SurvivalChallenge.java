package me.shivamCode.sc;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class SurvivalChallenge extends JavaPlugin implements Listener {

	public boolean enabled = true;

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {

			@Override
			public void run() {
				for (Player p : Bukkit.getOnlinePlayers()) {
					if (p.getSaturation() > 10) p.setSaturation(10);
					p.setGravity(true);
				}

			}
		}, 20L, 20L);

//		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
//
//			@Override
//			public void run() {
//				for (Player p : Bukkit.getOnlinePlayers()) {
//					if (p.getFallDistance() > 2f) {
//						p.setVelocity(p.getVelocity().add(new Vector(0, 0.4, 0).multiply(2f)));
//					}
//				}
//
//			}
//		}, 2L, 2L);
	}

	@EventHandler
	public void on(EntityDamageEvent e) {
		if (!enabled) return;
		if (e.getEntity() instanceof Player) {
//			Player p = (Player) e.getEntity();
			e.setDamage(e.getDamage() * 2);
		}
	}
//
//	@EventHandler
//	public void on(PlayerMoveEvent e) {
//		Location to = e.getTo();
//		Location from = e.getFrom();
//
//		double dx = to.getX() - from.getX();
//		double dy = to.getY() - from.getY();
//		double dz = to.getZ() - from.getZ();
//
//		Location newLoc = fto rom.clone();
//		newLoc.add(dx * 2, dy * (dy < 0 ? 1 : 2), dz * 2);
//		newLoc.setDirection(to.getDirection());
//		e.setTo(newLoc);
//
//	}

	@EventHandler
	public void on(EntityDamageByEntityEvent e) {
		if (!enabled) return;
		if (e.getDamager() instanceof Player) {
			Entity en = e.getEntity();
			EntityType type = en.getType();

			switch (type) {
			case ZOMBIE:
			case SPIDER:
			case SKELETON: {
				e.setDamage(e.getDamage() / 3.0);
			}
			default:
				break;
			}
		}
	}

//	@EventHandler
//	public void onPlayerRegainHealth(EntityRegainHealthEvent e) {
//		if (!enabled) return;
////		if (e.getRegainReason() == RegainReason.SATIATED || e.getRegainReason() == RegainReason.REGEN || e.getRegainReason() =/))
//		switch (e.getRegainReason()) {
//		case SATIATED:
//		case EATING:
//		case REGEN: {
//			e.setCancelled(true);
//		}
//		default:
//			break;
//		}
//
//		e.setCancelled(true);
//	}

//	@EventHandler(priority = EventPriority.HIGH)
//	public void onCreatureSpawnEvent(CreatureSpawnEvent e) {
//		if (!enabled) return;
//		EntityType type = e.getEntity().getType();
//		switch (type) {
//		case ZOMBIE:
//		case SPIDER:
//		case SKELETON: {
//			World w = e.getLocation().getWorld();
//			LivingEntity en = (LivingEntity) w.spawnEntity(e.getLocation(), type);
//
//			e.getEntity().getAttribute(Attribute.GENERIC_MAX_HEALTH)
//					.setBaseValue(e.getEntity().getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue() * 40);
//			e.getEntity().setHealth(e.getEntity().getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue() * 40);
//
//			en.getAttribute(Attribute.GENERIC_MAX_HEALTH)
//					.setBaseValue(en.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue() * 30);
//			en.setHealth(en.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue() * 30);
//
//			en.setCanPickupItems(true);
//			Bukkit.getLogger().info("spawned " + type.toString());
//			break;
//		}
//		default:
//			break;
//
//		}
//	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("sc")) {

			enabled = !enabled;
			sender.sendMessage("§aSurvivalChallenge enabled = " + enabled);
		}

		return true;
	}

}
