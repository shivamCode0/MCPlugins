package me.shivamcode.grapple;

import java.util.ArrayList;
import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public class ShivamGrapple extends JavaPlugin implements Listener {

	private ArrayList<Player> nofall = new ArrayList<Player>();
	private ArrayList<Player> onCooldown = new ArrayList<Player>();

	// Map to store cooldowns for getting grappling hooks
//	public HashMap<UUID, Integer> getghookcd = new HashMap<UUID, Integer>();

	int cooldown = 40;

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
//		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
//			@Override
//			public void run() {
//				try {
//					getghookcd.forEach((key, value) -> {
//						if (getghookcd.isEmpty()) return;
//						int newValue = value - 1;
//						getghookcd.remove(key);
//						if (newValue > 0) getghookcd.put(key, newValue);
//					});
//				} catch (Exception e) {
//				}
//			}
//		}, 20, 20);
	}

	@EventHandler
	public void onGrappleThrow(PlayerFishEvent e) {
		Player p = e.getPlayer();
		ItemStack i = p.getInventory().getItemInMainHand();
		if (i.getItemMeta().getLore() == null || !(i.getItemMeta().getLore().get(4).contains("Grappling"))) return;
		int power = Integer.parseInt(i.getItemMeta().getLore().get(5).split(": ")[1]) - 1;
//		p.sendMessage("Power: " + power);
		if (onCooldown.contains(p) && !p.hasPermission("shivam.grapple.nocooldown")) {
			p.sendMessage("§cThe grappling hook is on a cooldown of "
					+ (Math.round(((double) cooldown / 20d) * 100.0) / 100.0) + " seconds.");
			e.setCancelled(true);
			return;
		}
		if (e.getState().equals(PlayerFishEvent.State.FISHING)) return;
		Location target = (Location) e.getHook().getLocation();
		if (target == null) {
			e.setCancelled(true);
			return;
		}
		org.bukkit.inventory.meta.Damageable im = (org.bukkit.inventory.meta.Damageable) i.getItemMeta();
		im.setDamage(im.getDamage() + 2);
		i.setItemMeta((ItemMeta) im);
		p.getInventory().setItemInMainHand(i);
		Vector v = getVectorForPoints(p.getLocation(), target);
		if (!nofall.contains(p)) nofall.add(p);
//		if (v.getY() < 0)
//			v.setY(0.3);

		if (power == 0) v = v.multiply(new Vector(1.2, 1.8, 1.2));
		if (power == 1) v = v.multiply(2.0);
		if (power == 2) v = v.multiply(8.0);
		if (power == 3) v = v.multiply(30.0);

		if (power == 0 && v.getY() < 0.6) v.setY(0.6);
		if (power == 1 && v.getY() < 0.9) v.setY(0.9);
		if (power == 2 && v.getY() < 1.2) v.setY(1.2);
		if (power == 3 && v.getY() < 1.5) v.setY(1.5);

		if (power == 0 && v.getY() > 1.5) v.setY(1.5);
		if (power == 1 && v.getY() > 1.4) v.setY(1.4);
		if (power == 2 && v.getY() > 1.8) v.setY(1.8);
		if (power == 3 && v.getY() > 2.2) v.setY(2.2);

		p.setVelocity(v);
		onCooldown.add(p);
		Bukkit.getScheduler().scheduleSyncDelayedTask(this, new Runnable() {
			@Override
			public void run() {
				onCooldown.remove(p);
			}
		}, Math.max(cooldown - 3, 0));
//         e.setCancelled(true);
	}

	@EventHandler
	public void onEntityDamage(EntityDamageEvent e) {
		if (!(e.getEntity() instanceof Player)) return;
		if (!e.getCause().equals(DamageCause.FALL)) return;
		Player p = (Player) e.getEntity();
		if (nofall.contains(p)) {
			e.setCancelled(true);
			nofall.remove(p);
		}
	}

	/**
	 * From @see <a href="https://www.youtube.com/watch?v=lBvecTes_sk">[Bukkit
	 * Coding] Episode 56: Grappling Hooks</a> by Pogostick29
	 * 
	 * @param l1
	 * @param l2
	 * @return
	 */
	private Vector getVectorForPoints(Location l1, Location l2) {
		double g = -0.08;
		double d = l2.distance(l1);
		double t = d;
		double vX = (1.0 + .07 * t) * (l2.getX() - l1.getX()) / t;
		double vY = (1.0 + .03 * t) * (l2.getY() - l1.getY()) / t - .5 * g * t;
		double vZ = (1.0 + .07 * t) * (l2.getZ() - l1.getZ()) / t;
		return new Vector(vX, vY, vZ);
	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (!(sender instanceof Player)) {
			sender.sendMessage("§cYou are not a player.");
			return false;
		}
		Player p = (Player) sender;
		if (cmd.getName().equalsIgnoreCase("grapplinghook")) {
			ItemStack is = new ItemStack(Material.FISHING_ROD, 1);
			ItemMeta im = is.getItemMeta();
			if (args.length == 1) {
				try {
					int power = Integer.parseInt(args[0]) - 1;
					if (!sender.hasPermission("shivam.grapple." + power)) {
						sender.sendMessage("§cYou don't have the permission to get that power grappling hook.");
						return false;
					}
					boolean checkCooldown = !p.isOp();
					boolean addToCooldown = true;
//					if (checkCooldown && getghookcd.containsKey(p.getUniqueId())) {
//						p.sendMessage("§8[§aServer§8] §cYou have to wait " + getghookcd.get(p.getUniqueId())
//								+ " seconds before you get a grappling hook.");
//						return false;
//					} else if (addToCooldown) {
//						int cooldown = 600;
//						getghookcd.put(p.getUniqueId(), cooldown);
//					}
					String gName = "Error";

					switch (power) {
					case 1: {
						gName = "§9Powerful Grappling Hook";
						break;
					}
					case 2: {
						gName = "§5Very Powerful Grappling Hook";
						break;
					}
					case 3: {
						gName = "§6Extremely Powerful Grappling Hook";
						break;
					}
					case 0:
					default:
						gName = "§aGrappling Hook";
					}
					im.setDisplayName(gName);
					im.setLore(Arrays.asList("§8You can use this to swing", "§8yourself into the air!", "§a",
							"§c2 Second Cooldown", "§8Grappling Hook", "§cPower: " + (power + 1)));
					im.addItemFlags(ItemFlag.HIDE_ENCHANTS);
					is.setItemMeta(im);
					is.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 1);
					p.getInventory().addItem(is);
					p.sendMessage("§aYou got a grappling hook!");
					return true;
				} catch (Exception e) {
					p.sendMessage("§cInvalid power.");
				}
			} else p.sendMessage("§cUsage: /" + cmd.getName() + " <power>");
		} else if (cmd.getName().equalsIgnoreCase("grapplecooldown")) {

			if (args.length == 1) {
				try {

					if (!sender.hasPermission("shivam.grapple.cooldown")) {
						sender.sendMessage("§cYou don't have the permission to change the cooldown.");
						return false;
					}
					int newC = Integer.parseInt(args[0]);
					cooldown = newC;

				} catch (Exception e) {
					p.sendMessage("§cInvalid or error.");
				}
			} else p.sendMessage("§cUsage: /" + cmd.getName() + " <power>");
		}

		return false;
	}
}
