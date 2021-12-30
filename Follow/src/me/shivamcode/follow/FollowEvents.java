package me.shivamcode.follow;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerArmorStandManipulateEvent;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerHarvestBlockEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerItemMendEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPickupArrowEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerShearEntityEvent;
import org.bukkit.event.player.PlayerTakeLecternBookEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class FollowEvents implements Listener {
	Follow pl;

	public FollowEvents(Follow f) {
		this.pl = f;
	}

	@EventHandler
	public void on(PlayerMoveEvent e) {
		Player p = e.getPlayer();
		if (pl.followMap.containsKey(p.getUniqueId())) {
			if (e.getFrom().distanceSquared(e.getTo()) > 0.05d) e.setCancelled(true);
			return;
		}
		List<UUID> followerUUIDs = Util.findKeys(pl.followMap, p.getUniqueId());
//		List<Player> followers = Util.findKeys(followMap, p.getUniqueId()).stream().map(v -> Bukkit.getPlayer(v)).collect(Collectors.toList());
		List<Player> followers = new ArrayList<Player>();
		for (UUID u : followerUUIDs) {
			try {
				followers.add(Bukkit.getPlayer(u));
			} catch (Exception exception) {
				// TODO: Add some code here
				// Probably the player disconnected but was still in followMap

			}
		}

		for (Player f : followers) {
			f.teleport(p.getLocation(), TeleportCause.PLUGIN);
			f.setVelocity(p.getVelocity());
//			f.getInventory().setContents(p.getInventory().getContents());
		}

	}

	@EventHandler
	public void on(InventoryOpenEvent e) {
		Player p = (Player) e.getPlayer();
		Util.findKeys(pl.followMap, p.getUniqueId()).forEach(uuid -> {
			Player f = Bukkit.getPlayer(uuid);

//					f.getInventory().setItemInMainHand(p.getInventory().getItemInMainHand());
//					f.getInventory().setItemInOffHand(p.getInventory().getItemInOffHand());

			f.openInventory(f.getInventory());

		});

	}

	@EventHandler
	public void on(InventoryCloseEvent e) {
		Player p = (Player) e.getPlayer();
		Util.findKeys(pl.followMap, p.getUniqueId()).forEach(uuid -> {
			Player f = Bukkit.getPlayer(uuid);

//					f.getInventory().setItemInMainHand(p.getInventory().getItemInMainHand());
//					f.getInventory().setItemInOffHand(p.getInventory().getItemInOffHand());

			f.closeInventory();
		});

	}

	@EventHandler
	public void on(PlayerQuitEvent e) {
		Player p = e.getPlayer();
		if (pl.followMap.containsKey(p.getUniqueId())) pl.stopPlayer(p);
		Util.findKeys(pl.followMap, p.getUniqueId()).forEach(u -> {
			Player p2 = Bukkit.getPlayer(u);
			p2.sendMessage(ChatColor.RED + "You stopped spectating because " + p.getDisplayName() + ChatColor.RESET
					+ ChatColor.RED + " disconnected");
			pl.stopPlayer(u);
		});
	}

	@EventHandler
	public void on(PlayerDeathEvent e) {
		Player p = e.getEntity();
		if (pl.followMap.containsKey(p.getUniqueId())) pl.stopPlayer(p);
		Util.findKeys(pl.followMap, p.getUniqueId()).forEach(u -> {
			Player p2 = Bukkit.getPlayer(u);
			p2.sendMessage(ChatColor.RED + "You stopped spectating because " + p.getDisplayName() + ChatColor.RESET
					+ ChatColor.RED + " died!");
			pl.stopPlayer(u);
		});
	}

	@EventHandler
	public void on(PlayerArmorStandManipulateEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerBedEnterEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerDropItemEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerEditBookEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerFishEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerHarvestBlockEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerInteractAtEntityEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerInteractEntityEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerInteractEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerItemConsumeEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerItemDamageEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerItemHeldEvent e) {
		Player p = e.getPlayer();
		if (pl.followMap.containsKey(p.getUniqueId())) {
			e.setCancelled(true);
			p.sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		} else {
			Util.findKeys(pl.followMap, p.getUniqueId()).forEach(uuid -> {
				Player f = Bukkit.getPlayer(uuid);

//				f.getInventory().setItemInMainHand(p.getInventory().getItemInMainHand());
//				f.getInventory().setItemInOffHand(p.getInventory().getItemInOffHand());

				f.getInventory().setHeldItemSlot(p.getInventory().getHeldItemSlot());
			});
		}
	}

	@EventHandler
	public void on(PlayerItemMendEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
//			e.getPlayer().sendMessage(
//					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerPickupArrowEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
//			e.getPlayer().sendMessage(
//					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerPickupItemEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
//			e.getPlayer().sendMessage(
//					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerShearEntityEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(PlayerTakeLecternBookEvent e) {
		if (pl.followMap.containsKey(e.getPlayer().getUniqueId())) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(
					ChatColor.RED + "You cannot do that while following someone. Use /stopfollow to stop following.");
		}
	}

	@EventHandler
	public void on(EntityDamageByEntityEvent e) {
		if (e.getDamager() instanceof Player) {
			Player p = (Player) e.getDamager();
			if (pl.followMap.containsKey(p.getUniqueId())) {
				e.setCancelled(true);
				p.sendMessage(ChatColor.RED
						+ "You cannot do that while following someone. Use /stopfollow to stop following.");
			}
		}
	}

	@EventHandler
	public void on(FoodLevelChangeEvent e) {
		if (e.getEntity() instanceof Player) {
			Player p = (Player) e.getEntity();
			if (pl.followMap.containsKey(p.getUniqueId())) {
				e.setCancelled(true);

			} else {
				Util.findKeys(pl.followMap, p.getUniqueId()).forEach(uuid -> {
					Player f = Bukkit.getPlayer(uuid);

					f.setFoodLevel(p.getFoodLevel());
				});
			}
		}
	}

	@EventHandler
	public void on(EntityDamageEvent e) {
		if (e.getEntity() instanceof Player) {
			Player p = (Player) e.getEntity();
			if (pl.followMap.containsKey(p.getUniqueId())) {
				e.setCancelled(true);
			} else {
				Util.findKeys(pl.followMap, p.getUniqueId()).forEach(uuid -> {
					Player f = Bukkit.getPlayer(uuid);

					f.getAttribute(Attribute.GENERIC_MAX_HEALTH)
							.setBaseValue(p.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue());
					f.setHealth(p.getHealth());
				});
			}
		}
	}

	@EventHandler
	public void on(EntityTargetEvent e) {
		if (e.getTarget() instanceof Player) {
			Player t = (Player) e.getTarget();
			if (pl.followMap.containsKey(t.getUniqueId())) {
				e.setTarget(Bukkit.getPlayer(pl.followMap.get(t.getUniqueId())));
			}
		}
	}
}
