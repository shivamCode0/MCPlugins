package me.shivamcode.follow;

import java.util.HashMap;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class Follow extends JavaPlugin {

	public String version = "0.0.0";
	public String suffix = ChatColor.DARK_GRAY + " (Plugin: Follow by shivamCode)";

	public HashMap<UUID, UUID> followMap = new HashMap<UUID, UUID>();
//	public HashMap<UUID, ItemStack> mainHandItemMap = new HashMap<UUID, ItemStack>();
//	public HashMap<UUID, ItemStack> offHandItemMap = new HashMap<UUID, ItemStack>();

	public HashMap<UUID, ItemStack[]> invMap = new HashMap<UUID, ItemStack[]>();
	public HashMap<UUID, Location> locMap = new HashMap<UUID, Location>();
	public HashMap<UUID, Double> healthMap = new HashMap<UUID, Double>();
	public HashMap<UUID, Double> maxHealthMap = new HashMap<UUID, Double>();
	public HashMap<UUID, Integer> hungerMap = new HashMap<UUID, Integer>();
	public HashMap<UUID, GameMode> gmMap = new HashMap<UUID, GameMode>();

	int cooldown = 40;

	public void stopPlayer(Player p) {
		Player t = Bukkit.getPlayer(followMap.get(p.getUniqueId()));
		UUID u = p.getUniqueId();
		t.showPlayer(this, p);
		p.showPlayer(this, t);
		followMap.remove(u);
//		p.getInventory().setItemInMainHand(mainHandItemMap.get(u));
//		p.getInventory().setItemInOffHand(offHandItemMap.get(u));
//		mainHandItemMap.remove(u);
//		offHandItemMap.remove(u);
		p.getInventory().setContents(invMap.get(u));
		p.teleport(locMap.get(u));
		p.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(maxHealthMap.get(u));
		p.setHealth(healthMap.get(u));
		p.setFoodLevel(hungerMap.get(u));
		p.setGameMode(gmMap.get(u));
	}

	public void stopPlayer(UUID u) {
		stopPlayer(Bukkit.getPlayer(u));
	}

	public boolean doesAlert() {
		return getConfig().getBoolean("alert-players", true);
	}

	public void onEnable() {
		getConfig().options().copyDefaults(true);
		saveConfig();
		version = getDescription().getVersion();
		suffix = ChatColor.DARK_GRAY + " (Follow " + version + ")";
		Bukkit.getServer().getPluginManager().registerEvents(new FollowEvents(this), this);
		Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override
			public void run() {
				followMap.forEach((k, v) -> {
					try {
						Player p = Bukkit.getPlayer(k);
						Player t = Bukkit.getPlayer(v);
						p.sendMessage(ChatColor.GREEN + "To stop following " + t.getDisplayName() + ChatColor.RESET
								+ ChatColor.GREEN + ", use /stopfollow");
						if (doesAlert()) t.sendMessage("" + ChatColor.AQUA + p.getDisplayName() + ChatColor.RESET
								+ ChatColor.GOLD + " is following you!" + suffix);
					} catch (Exception e) {
						// TODO: add code here
					}
				});
			}
		}, 0L, 1200L /* 1 minute */);

		Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override
			public void run() {
				followMap.forEach((k, v) -> {
					try {
						Player p = Bukkit.getPlayer(k);
						Player t = Bukkit.getPlayer(v);

						p.teleport(t.getLocation());

//						p.getInventory().setItemInMainHand(t.getInventory().getItemInMainHand());
//						p.getInventory().setItemInOffHand(t.getInventory().getItemInOffHand());

						p.getInventory().setContents(t.getInventory().getContents());
						p.getInventory().setHeldItemSlot(t.getInventory().getHeldItemSlot());

						p.getAttribute(Attribute.GENERIC_MAX_HEALTH)
								.setBaseValue(t.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue());
						p.setHealth(t.getHealth());
						p.setFoodLevel(t.getFoodLevel());
						p.setGameMode(t.getGameMode());

					} catch (Exception e) {
						// TODO: add code here
					}
				});
			}
		}, 0L, 15L /* .75 seconds */);
	}

	public void onDisable() {
		for (UUID u : followMap.keySet()) stopPlayer(u);
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (!(sender instanceof Player)) {
			sender.sendMessage("§cYou are not a player.");
			return true;
		}
		Player p = (Player) sender;
		UUID u = p.getUniqueId();
		if (cmd.getName().equalsIgnoreCase("follow")) {

			if (args.length != 1) {
				sender.sendMessage(ChatColor.GOLD + "-".repeat(30));
				sender.sendMessage(ChatColor.AQUA + "/follow <player>");
				sender.sendMessage("" + ChatColor.GRAY + ChatColor.ITALIC
						+ "The follow command lets you spectate another player in first-person while having their inventory and health to know exactly what they are seeing.");
				sender.sendMessage("");
				sender.sendMessage(
						ChatColor.AQUA + "/stopfollow" + ChatColor.GRAY + ChatColor.ITALIC + " - Self-explanatory");
				sender.sendMessage(ChatColor.DARK_AQUA + "Follow " + version + " made by shivamCode");
				sender.sendMessage(ChatColor.GOLD + "-".repeat(30));
			} else {
				try {

					Player t = Bukkit.getPlayer(args[0]);
					if (t.getUniqueId().equals(p.getUniqueId())) {
						p.sendMessage(ChatColor.RED + "You can't follow yourself!");
						return true;
					}
					if (followMap.containsKey(u)) stopPlayer(p);
					followMap.put(u, t.getUniqueId());
					p.hidePlayer(this, t);
					t.hidePlayer(this, p);
//					mainHandItemMap.put(p.getUniqueId(), p.getInventory().getItemInMainHand());
//					offHandItemMap.put(p.getUniqueId(), p.getInventory().getItemInOffHand());
//					p.getInventory().setItemInMainHand(t.getInventory().getItemInMainHand());
//					p.getInventory().setItemInOffHand(t.getInventory().getItemInOffHand());
					invMap.put(u, p.getInventory().getContents());
					locMap.put(u, p.getLocation());
					maxHealthMap.put(u, p.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue());
					healthMap.put(u, p.getHealth());
					hungerMap.put(u, p.getFoodLevel());
					gmMap.put(u, p.getGameMode());

					p.sendMessage(ChatColor.GREEN + "You are now following " + ChatColor.DARK_AQUA + ChatColor.BOLD
							+ t.getDisplayName() + suffix);
					if (doesAlert()) t.sendMessage("" + ChatColor.AQUA + p.getDisplayName() + ChatColor.RESET
							+ ChatColor.GOLD + " started following you!" + suffix);
				} catch (Exception e) {
					sender.sendMessage(ChatColor.RED + "Could not find player!");
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("stopfollow")) {

			if (followMap.containsKey(u)) {
				Player t = Bukkit.getPlayer(followMap.get(u));
				p.sendMessage(ChatColor.GREEN + "You stopped following " + ChatColor.DARK_AQUA + ChatColor.BOLD
						+ t.getDisplayName());

				t.sendMessage("" + ChatColor.AQUA + p.getDisplayName() + ChatColor.RESET + ChatColor.GOLD
						+ "stopped following you!" + suffix);

				stopPlayer(u);
			} else p.sendMessage(ChatColor.RED + "You are not following anyone!" + suffix);

		}

		return true;
	}
}
