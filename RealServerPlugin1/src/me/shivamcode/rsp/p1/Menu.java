package me.shivamcode.rsp.p1;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Menu implements Listener {

	private SettingsManager sm;
	private Main pl;

	public Menu(Main p) {
		this.pl = p;
		this.sm = SettingsManager.getInstance();
	}

	private ConfigurationSection getPlayerDisabledMenuList() {
		var l = sm.get("data").getConfigurationSection("players-server-menu-disabled");
		if (l == null)
			return sm.get("data").createSection("players-server-menu-disabled");
		else return l;
	}

	@EventHandler
	public void on(PlayerInteractEvent e) {
		if (e.getItem() == null) return;
		ItemMeta im = e.getItem().getItemMeta();
		if (!im.hasLore() || !im.getLore().get(0).contains("Opens the server menu"))
			return;
		else {
			e.setCancelled(true);
			e.getPlayer().chat("/menu");
		}
	}

	@EventHandler
	public void on(PlayerJoinEvent e) {
		var p = e.getPlayer();
		Bukkit.getScheduler().scheduleSyncDelayedTask(pl, () -> {
			var a = getPlayerDisabledMenuList();
			if (!a.getBoolean(p.getUniqueId().toString(), false))
				if (!giveMenu(p)) p.sendMessage("§cYour inventory was full, so you didn't get a menu.");
		}, 5L);
	}

	@EventHandler
	public void on(PlayerDropItemEvent e) {
		if (e.getPlayer().getGameMode().equals(GameMode.CREATIVE)) return;
		ItemMeta im = e.getItemDrop().getItemStack().getItemMeta();
		if (!im.hasLore() || !im.getLore().get(0).contains("Opens the server menu"))
			return;
		else {
//			e.setCancelled(true);
			e.getItemDrop().remove();
			e.getPlayer().sendMessage("§aYour dropped your server menu. Use /getmenu to get it back.");
//			e.getPlayer().sendMessage("§cYou cannot drop that item.");
		}
	}

	@EventHandler
	public void on(InventoryClickEvent e) {
//		print("a" + isMenu(e.getClickedInventory().getItem(e.getSlot())));
//		print("a" + isMenu(e.getCurrentItem()));

//		print("clicked: " + e.getClickedInventory().getType().toString());
//		print("inv: " + e.getInventory().getType().toString());
//		print("slot: " + e.getSlot());
////		print("rawslot: " + e.getRawSlot());
//		print("slot type: " + e.getSlotType().toString());
//		print("currentitem: " + e.getCurrentItem().getType().toString());
//		print("currentitem: " + e.getin);
//		print("------------------------");
//		print("");
//		var invType = e.getInventory().getType();
		if (e.getClickedInventory() == null || !e.getClickedInventory().getType().equals(InventoryType.PLAYER)) return;
		if (e.getSlot() != 8) return;
		if (e.getWhoClicked().getGameMode().equals(GameMode.CREATIVE)) return;
		if (isMenu(e.getCurrentItem())) {
			e.setCancelled(true);
//			e.getWhoClicked().sendMessage("§cYou cannot move that item.");
		}
	}

//	private void print(String string) {
//		var shivamCode = Bukkit.getPlayer("shivamCode");
//		if (shivamCode != null)
//			shivamCode.sendMessage(string);
//		else Bukkit.getLogger().info(string);
//
//	}
	public void doStuff(Player p) {
		doStuff(p, true);
	}

	public void doStuff(Player p, boolean toggle) {
		var a = getPlayerDisabledMenuList();

		ItemStack i_tmp = p.getInventory().getItem(8);
		if (isMenu(i_tmp)) {
			p.getInventory().clear(8);
			a.set(p.getUniqueId().toString(), true);
			sm.save("data");
			p.sendMessage("§aYour server menu was removed. Use /getmenu to get it back.");
			return;
		}

		boolean success = giveMenu(p);
		if (success) {
			p.sendMessage("§aYou recieved a server menu. Use /getmenu again to remove it.");
			a.set(p.getUniqueId().toString(), false);
			sm.save("data");
		} else p.sendMessage("§cYour inventory was full, so you didn't get a menu.");
	}

	boolean giveMenu(Player p) {
		ItemStack oldItem = p.getInventory().getItem(8);
		if (isMenu(oldItem)) return true;

		ItemStack is = new ItemStack(Material.COMPASS);
		ItemMeta im = is.getItemMeta();
		im.setDisplayName("§9Server Menu §7(Right-click)");
		im.setLore(Arrays.asList("§8Opens the server menu"));
		im.addItemFlags(ItemFlag.HIDE_ENCHANTS);
		is.setItemMeta(im);
//		is.addUnsafeEnchantment(Enchantment.ARROW_INFINITE, 1);

		p.getInventory().setItem(8, is);

		if (oldItem != null) {
			ItemStack overflow = p.getInventory().addItem(oldItem).get(0);
			if (overflow != null) {
				p.getInventory().setItem(8, overflow);
				return false;
			}
		}
		return true;
	}

	boolean isMenu(ItemStack is) {
		if (is == null) return false;
		ItemMeta im = is.getItemMeta();
		return (im != null && im.hasLore() && im.getLore().get(0).contains("Opens the server menu"));

	}
}
