package me.shivamCode.rtp;

import java.io.File;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.World.Environment;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import io.papermc.lib.PaperLib;

public class Util {
	private Main m;
	private ConcurrentHashMap<UUID, Integer> rtpcd = new ConcurrentHashMap<UUID, Integer>();
	private Random r;
	public FileConfiguration cf;

	public Util(Main m) {
		r = new Random();
		this.m = m;

//		cf.options().copyDefaults(true);
//		m.saveConfig();
		File configFile = new File(m.getDataFolder(), "config.yml");
		FileConfiguration config = YamlConfiguration.loadConfiguration(configFile);
		this.cf = config;
		cf.options().copyDefaults(true);

		Bukkit.getScheduler().scheduleSyncRepeatingTask(m, new Runnable() {
			@Override
			public void run() {
				try {
					rtpcd.forEach((key, value) -> {
						if (rtpcd.isEmpty()) return;
						int newValue = value - 1;
						rtpcd.remove(key);
						if (newValue > 0) rtpcd.put(key, newValue);
					});
				} catch (Exception e) {
				}
			}
		}, 20, 20);
	}

	private void rtp2(Player p, int tries, int maxTries, boolean addToCooldown) {
		rtp2(p, tries, maxTries, addToCooldown, addToCooldown);
	}

	public void rtp(Player p, int tries, int maxTries, boolean addToCooldown, boolean checkCooldown) {
		Bukkit.getServer().getScheduler().runTaskAsynchronously(m, () -> {
			rtp2(p, tries, maxTries, addToCooldown, checkCooldown);
		});
	}

	private void rtp2(Player p, int tries, int maxTries, boolean addToCooldown, boolean checkCooldown) {
		if (checkCooldown && rtpcd.containsKey(p.getUniqueId())) {
			p.sendMessage("§8[§bRandomTP§8] §cYou have to wait " + rtpcd.get(p.getUniqueId())
					+ " seconds before you can use /rtp again.");
			return;
		} else if (addToCooldown) {
			int cooldown = cf.getInt("rtpworlds." + p.getWorld().getName() + ".cooldown", 30);
			rtpcd.put(p.getUniqueId(), cooldown);
		}
		if (tries >= maxTries) {
			p.sendMessage(ChatColor.RED + "Internal error: Too many tries, please try again in 5 seconds.");
			rtpcd.remove(p.getUniqueId());
			if (addToCooldown) {
				rtpcd.put(p.getUniqueId(), 5);
			}
			return;
		} else {
			World w = p.getWorld();
			if (cf.contains("rtpworlds." + w.getName() + ".enabled")
					&& cf.getBoolean("rtpworlds." + w.getName() + ".enabled")) {
				int maxX = cf.getInt("rtpworlds." + w.getName() + ".maxx", 800);
				int minX = cf.getInt("rtpworlds." + w.getName() + ".minx", -maxX);
				int maxZ = cf.getInt("rtpworlds." + w.getName() + ".maxz", maxX);
				int minZ = cf.getInt("rtpworlds." + w.getName() + ".minz", -maxZ);
				int maxT = cf.getInt("rtpworlds." + w.getName() + ".maxtries", 50);
				int x = r.nextInt(Math.abs(minX) + maxX) + minX;
				int z = r.nextInt(Math.abs(minZ) + maxZ) + minZ;
//				p.sendMessage("a");
//				if (w.getChunkAt(x, z) == null) {
//					rtp2(p, tries + 1, maxT, false);
//					return;
//				}
//				if (w.getChunkAt(x, z) == null || !w.getChunkAt(x, z).isLoaded()) {
//					rtp2(p, tries + 1, maxT, false);
//					return;
//				}
//				p.sendMessage("a" + x + " " + z + " " + w.getChunkAt(x, 5).isLoaded());
				if (tries == 0) p.sendMessage("§8[§bRandomTP§8] §bFinding a safe teleport location...");
				if (cf.getBoolean("only-generated-chunks", false) && !PaperLib.isChunkGenerated(w, x, z)) {
					rtp2(p, tries + 1, maxT, false);
					return;
				}
				PaperLib.getChunkAtAsync(w, x, z, true).thenAccept(chunk -> {
//					if (chunk == null) {
//						rtp2(p, tries + 1, maxT, false);
//						return;
//					}
					int y1 = w.getHighestBlockYAt(x, z) + 1;
					if (w.getEnvironment().equals(Environment.NETHER)) {
						for (int i = 253; i > 2; i--) {
							if (w.getBlockAt(new Location(w, x, i, z)).getType().equals(Material.AIR)
									&& !w.getBlockAt(new Location(w, x, i - 1, z)).getType().equals(Material.AIR)
									&& !w.getBlockAt(new Location(w, x, i - 1, z)).getType().equals(Material.BEDROCK)
									&& w.getBlockAt(new Location(w, x, i + 1, z)).getType().equals(Material.AIR)
									&& w.getBlockAt(new Location(w, x, i + 2, z)).getType().equals(Material.AIR)) {
								y1 = i;
								break;
							}
						}
					}
					final int y = y1;
					boolean safe = true;
					Material[] unsafeMaterials = { Material.LAVA, Material.WATER, Material.AIR, Material.FIRE,
							Material.CACTUS, Material.SUGAR_CANE, Material.NETHER_WART };
					for (Material m : unsafeMaterials) if (w.getBlockAt(x, y - 2, z).getType().equals(m)) {
						safe = false;
						break;
					}
					if (safe) {
//						Bukkit.getServer().getScheduler().runTask(m, () -> {
						tp(p, w, x, y, z, tries);
//						});
					} else rtp2(p, tries + 1, maxT, false);
				});

			} else {
				p.sendMessage(ChatColor.RED + "You cannot do that in this world!");
				if (addToCooldown) rtpcd.remove(p.getUniqueId());
			}
		}
	}

	private void tp(Player p, World w, int x, int y, int z, int tries) {
//		PaperLib.getChunkAtAsync(w, x, z, true).thenAcceptAsync(chunk -> {
		PaperLib.teleportAsync(p, new Location(w, x + .5, y, z + .5)).thenAccept(res -> {
			if (res)
				p.sendMessage("§8[§bRandomTP§8] §bYou have been randomly teleported to (" + x + ", " + y + ", " + z
						+ "). §8" + tries);
			else p.sendMessage("§cThere was an error during async teleportation.");
			p.setFallDistance(0);
		});
//		});
//		PaperLib.getChunkAtAsync(w, x, z, true).thenAcceptAsync(chunk -> {
////			p.teleport(new Location(w, x + .5, y + 2, z + .5));
//			p.sendMessage("§8[§bRandomTP§8] §bYou have been randomly teleported to (" + x + ", " + y + ", " + z
//					+ "). §8" + tries);
//
//			new BukkitRunnable() {
//				public void run() {
//					p.setFallDistance(0);
//					p.teleport(new Location(w, x + .5, y, z + .5));
//				}
//			}.runTaskLater(m, 7L);
//			new BukkitRunnable() {
//				public void run() {
//					p.setFallDistance(0);
////				p.teleport(new Location(w, x + .5, y, z + .5));
//				}
//			}.runTaskLater(m, 14L);
//		});
	}
}
