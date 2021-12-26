package me.shivamCode.compasstrack;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class Main extends JavaPlugin implements Listener {

	public HashMap<UUID, UUID> playerTrackList = new HashMap<UUID, UUID>();
	public String messagePrefix = "§8[§cCompass§bTrack§8] §8";
	
	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override public void run() {
				for (UUID pUUID : playerTrackList.keySet()) {
					Player p = Bukkit.getPlayer(pUUID);
					Player t = Bukkit.getPlayer(playerTrackList.get(pUUID));		
					p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(
							"§aYou are tracking " + t.getDisplayName() + "§b (" + (int) p.getLocation().distance(t.getLocation()) + " blocks away)§r§7 | §r§8 (/track)"
							));
					p.setCompassTarget(t.getLocation());			
				}
			}
		}, 5, 5);
	}
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("track")) {
			if (!(sender instanceof Player)) sender.sendMessage(messagePrefix + "§cOnly players can use this!");
			Player p = (Player) sender;
			if (args.length == 1) {
				try {
					Player t = Bukkit.getPlayer(args[0]);
					playerTrackList.put(p.getUniqueId(), t.getUniqueId());
					p.sendMessage(messagePrefix + "§aYou are now tracking " + t.getDisplayName());
					t.sendMessage(messagePrefix + "§a" + p.getDisplayName() + "§a is now tracking you");
					ItemStack is = new ItemStack(Material.COMPASS, 1);
					is.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 1);
					
					ItemMeta im = is.getItemMeta();
					im.setDisplayName("§r§bTracker §7 | §8 (/track)");
					im.addItemFlags(ItemFlag.HIDE_ENCHANTS);
					is.setItemMeta(im);
					
					if (p.getInventory().getItemInMainHand().getType().equals(Material.COMPASS)) p.getInventory().setItemInMainHand(is);
					else if (p.getInventory().getItemInOffHand().getType().equals(Material.COMPASS)) p.getInventory().setItemInOffHand(is);
					else {
						HashMap<Integer, ItemStack> leftOver = new HashMap<Integer, ItemStack>();
	                    leftOver.putAll(p.getInventory().addItem(is));
	                    if (!leftOver.isEmpty()) p.getWorld().dropItem(p.getLocation(), is);
	                    p.updateInventory();
	                    p.updateCommands();
					}
				} catch (Exception e) {
					p.sendMessage(messagePrefix + "§cSpecified player is invalid or is not online §7 | §8 CompassTrack by shivamCode");
				}
			} else p.sendMessage(messagePrefix + "§cUsage: /track <player> §7 | §8 CompassTrack by shivamCode");
		}
		return false;
	}
	@EventHandler public void on(PlayerQuitEvent e) {
		Player p = e.getPlayer();
//		if (playerTrackList.containsKey(p.getUniqueId())) {
//			playerTrackList.remove(p.getUniqueId());
//			Bukkit.getPlayer(playerTrackList.get(p.getUniqueId())).sendMessage(messagePrefix + p.getDisplayName() + "§8 is no longer tracking you because they became offline.");
//		}
		if (playerTrackList.containsValue(p.getUniqueId())) {
			Set<Player> trackers = new HashSet<Player>();
			for (UUID trackerUUID : getKeysByValue(playerTrackList, p.getUniqueId())) trackers.add(Bukkit.getPlayer(trackerUUID));
			for (Player p2 : trackers) {
				playerTrackList.remove(p2.getUniqueId());
				p2.sendMessage(messagePrefix + "You are no longer tracking " + p.getDisplayName() + " because they became offline.");
			}
		}
	}
	public static <T, E> Set<T> getKeysByValue(Map<T, E> map, E value) {
	    Set<T> keys = new HashSet<T>();
	    for (Entry<T, E> entry : map.entrySet()) if (Objects.equals(value, entry.getValue())) keys.add(entry.getKey());
	    return keys;
	}
}
