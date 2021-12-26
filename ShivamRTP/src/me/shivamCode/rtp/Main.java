package me.shivamCode.rtp;

import java.util.HashMap;
import java.util.Random;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public HashMap<UUID, Integer> rtpcd = new HashMap <UUID, Integer> ();
	Random r; 
	
	public void onEnable() {
		r = new Random();
		getConfig().options().copyDefaults(true);
		saveConfig();
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override public void run() {
				 try {
                    rtpcd.forEach((key, value) -> {
                        if (rtpcd.isEmpty()) return;
                        int newValue = value - 1;
                        rtpcd.remove(key);
                        if (newValue > 0) rtpcd.put(key, newValue);
                    });
                } catch (Exception e) {}
			}
		}, 20, 20);
	}
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("rtp")) {
            if (args.length == 0) {
                if (sender instanceof Player) {
                    Player p = (Player) sender;
                    rtp(p, 0, 10, true, !sender.isOp());
                } else sender.sendMessage(ChatColor.RED + "Only players can teleport themselves! Usage: /rtp [player]");
            }
            if (args.length == 1) {
                if (sender.isOp()) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        rtp(t, 0, 10, true, false);
                        sender.sendMessage("§8[§bRandomTP§8] §bYou randomly teleported " + t.getDisplayName());
                    } catch (Exception e) { sender.sendMessage(ChatColor.RED + "An error occured while finding player '" + args[0] + "'"); }
                } else sender.sendMessage(ChatColor.RED + "Usage: /rtp");
            }
        } 
		return false;
	}
	int absolute(int i) { return i > 0 ? i : -i; }
    public void rtp(Player p, int tries, int maxTries, boolean addToCooldown) { rtp(p, tries, maxTries, addToCooldown, addToCooldown); }
    public void rtp(Player p, int tries, int maxTries, boolean addToCooldown, boolean checkCooldown) {
        if (checkCooldown && rtpcd.containsKey(p.getUniqueId())) {
            p.sendMessage("§8[§bRandomTP§8] §cYou have to wait " + rtpcd.get(p.getUniqueId()) + " seconds before you can use /rtp again.");
            return;
        } else if (addToCooldown) {
            int cooldown = getConfig().getInt("rtpworlds." + p.getWorld().getName() + ".cooldown", 30);
            rtpcd.put(p.getUniqueId(), cooldown);
        }
        if (tries >= maxTries) {
            p.sendMessage(ChatColor.RED + "Internal error: Too many tries");
            if (addToCooldown) rtpcd.remove(p.getUniqueId());
            return;
        } else {
            World w = p.getWorld();
            if (getConfig().contains("rtpworlds." + w.getName() + ".enabled") && getConfig().getBoolean("rtpworlds." + w.getName() + ".enabled")) {
                int maxX = getConfig().getInt("rtpworlds." + w.getName() + ".maxx", 800);
                int minX = getConfig().getInt("rtpworlds." + w.getName() + ".minx", -maxX);
                int maxZ = getConfig().getInt("rtpworlds." + w.getName() + ".maxz", maxX);
                int minZ = getConfig().getInt("rtpworlds." + w.getName() + ".minz", -maxZ);
                int maxT =getConfig().getInt("rtpworlds." + w.getName() + ".maxtries", 50);
                int x = r.nextInt(absolute(minX) + maxX) + minX;
                int z = r.nextInt(absolute(minZ) + maxZ) + minZ;
                int y = w.getHighestBlockYAt(x, z) + 1;
                boolean safe = true;
                Material[] unsafeMaterials = {
                    Material.LAVA,
                    Material.WATER,
                    Material.AIR,
                    Material.FIRE,
                    Material.CACTUS,
                    Material.SUGAR_CANE
                };
                for (Material m: unsafeMaterials) if (w.getBlockAt(x, y - 2, z).getType().equals(m)) {
                	safe = false;
                	break;
                }
                if (safe) {
                    p.setFallDistance(0);
                    p.teleport(new Location(w, x + .5, y + 2, z + .5));
                    p.sendMessage("§8[§bRandomTP§8] §bYou have been randomly teleported to (" + x + ", " + y + ", " + z + "). §8" + tries);
                    getServer().getScheduler().scheduleSyncDelayedTask(this, new Runnable() {
                        public void run() {
                            p.setFallDistance(0);
                            p.teleport(new Location(w, x + .5, y, z + .5));
                        }
                    }, 10);
                    getServer().getScheduler().scheduleSyncDelayedTask(this, new Runnable() {
                        public void run() { p.setFallDistance(0); }
                    }, 20);
                } else rtp(p, tries + 1, maxT, false);
            } else {
                p.sendMessage(ChatColor.RED + "You cannot do that in this world!");
                if (addToCooldown) rtpcd.remove(p.getUniqueId());
            }
        }
    }
}
