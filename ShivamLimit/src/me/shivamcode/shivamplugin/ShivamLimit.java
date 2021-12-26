package me.shivamcode.shivamplugin;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.java.JavaPlugin;

@SuppressWarnings("deprecation")
public class ShivamLimit extends JavaPlugin implements Listener {

	public List<Material> limitedBlocks = Arrays.asList(Material.COMMAND_BLOCK, Material.REPEATING_COMMAND_BLOCK,
			Material.CHAIN_COMMAND_BLOCK, Material.LEGACY_COMMAND, Material.LEGACY_COMMAND_CHAIN,
			Material.LEGACY_COMMAND_REPEATING);

	public void onEnable() {
		Bukkit.getPluginManager().registerEvents(this, this);
		getConfig().options().copyDefaults(true);
		saveConfig();
	}

	@EventHandler
	public void on(BlockPlaceEvent e) {
		Player p = e.getPlayer();
		if (p.hasPermission("shivamlimit.nolimit"))
			return;
		for (Material m : limitedBlocks)
			if (e.getBlock().getType().equals(m))
				e.setCancelled(true);
	}

	@EventHandler
	public void on(BlockBreakEvent e) {
		Player p = e.getPlayer();
		if (p.hasPermission("shivamlimit.nolimit"))
			return;
		for (Material m : limitedBlocks)
			if (e.getBlock().getType().equals(m))
				e.setCancelled(true);
	}

	@EventHandler
	public void on(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		if (p.hasPermission("shivamlimit.nolimit"))
			return;
		for (Material m : limitedBlocks)
			if (e.getClickedBlock() != null && e.getClickedBlock().getType().equals(m))
				e.setCancelled(true);
	}
}
