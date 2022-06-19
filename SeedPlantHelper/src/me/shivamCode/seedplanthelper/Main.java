package me.shivamCode.seedplanthelper;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public String prefix = "" + ChatColor.DARK_GRAY + "[" + ChatColor.AQUA + "SeedPlantHelper" + ChatColor.DARK_GRAY
			+ "]" + ChatColor.RESET + " ";
	public Set<UUID> ep = new HashSet<UUID>();
//	private List<Material> cropBlocks = List.of(Material.WHEAT, Material.NETHER_WART, Material.BEETROOTS,
//			Material.CARROTS, Material.POTATOES);
	private Map<Material, Material> cropBlocks = Map.of( //
			Material.WHEAT, Material.WHEAT_SEEDS, //
			Material.NETHER_WART, Material.NETHER_WART, //
			Material.BEETROOTS, Material.BEETROOT_SEEDS, //
			Material.CARROTS, Material.CARROT, //
			Material.POTATOES, Material.POTATO //
	);
	private SettingsManager sm;

	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this);
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		List<String> l = sm.getData().getStringList("players");
		for (String s : l) {
			UUID u = UUID.fromString(s);
			ep.add(u);
		}
	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (sender instanceof Player) {
			Player p = (Player) sender;
			if (cmd.getName().equalsIgnoreCase("toggleseed")) {
				UUID u = p.getUniqueId();
				if (ep.contains(u)) {
					ep.remove(u);
					sm.getData().set("players", ep.stream().map(UUID::toString).collect(Collectors.toList()));
					p.sendMessage("§aDisabled Seed Plant Helper");
				} else {
					ep.add(u);
					sm.getData().set("players", ep.stream().map(UUID::toString).collect(Collectors.toList()));
					p.sendMessage("§aEnabled Seed Plant Helper");
				}
				sm.saveData();
			}
		} else sender.sendMessage("§cOnly players can use this command.");
		return false;
	}

	@EventHandler
	public void on(BlockPlaceEvent e) {
		Player p = e.getPlayer();
		if (!ep.contains(p.getUniqueId())) return;
		Block b = e.getBlock();
		if (!cropBlocks.keySet().contains(b.getType())) return;
//		p.sendMessage(b.getType().toString());
		goAround(b.getLocation(), true, b.getWorld().getBlockAt(lHelp(b.getLocation(), 0.0, -1.0, 0.0)).getType(),
				b.getType(), p);

	}

	public void goAround(Location l, boolean isStart, Material ground, Material crop, Player p) {
		Material m = l.getWorld().getBlockAt(l).getType();
		Material m2 = l.getWorld().getBlockAt(lHelp(l, 0.0, -1.0, 0.0)).getType();

		if (!m.equals(Material.AIR) && !isStart) return;
		if (!isStart && m2.equals(ground)) {
			if (!p.getGameMode().equals(GameMode.CREATIVE)) {
				Material cropItem = cropBlocks.get(crop);
				int i = p.getInventory().first(cropItem);
				if (i == -1) {
//				p.sendMessage("§cYou ran out of " + cropItem.toString().toLowerCase());
					return;
				}
				ItemStack is = p.getInventory().getItem(i);
				is.setAmount(is.getAmount() - 1);
				p.getInventory().setItem(i, is);
				p.updateInventory();
			}
			l.getWorld().getBlockAt(l).setType(crop);
		}

		Bukkit.getScheduler().scheduleSyncDelayedTask(this, new Runnable() {
			@Override
			public void run() {
				if (isStart || m2.equals(ground))
					for (Location l2 : List.of(lHelp(l, 1.0, 0.0, 1.0), lHelp(l, 1.0, 0.0, -1.0),
							lHelp(l, -1.0, 0.0, 1.0), lHelp(l, -1.0, 0.0, -1.0)))
						goAround(l2, false, ground, crop, p);
			}
		}, 4L);

	}

	public Location lHelp(Location l, double x, double y, double z) {
		return new Location(l.getWorld(), l.getX() + x, l.getY() + y, l.getZ() + z);
	}

}
