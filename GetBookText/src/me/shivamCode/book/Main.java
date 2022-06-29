package me.shivamCode.book;

import java.util.Arrays;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.plugin.java.JavaPlugin;

import net.md_5.bungee.api.ChatColor;

public class Main extends JavaPlugin implements Listener {

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("getbooktext")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("§You are not a player.");
				return false;
			}
			try {
				Player p = (Player) sender;
				ItemStack book = p.getInventory().getItemInMainHand();
				if (!Arrays.asList(Material.WRITABLE_BOOK, Material.WRITTEN_BOOK).contains(book.getType())) {
					sender.sendMessage("§You are not holding a book with text.");
					return false;
				}
				BookMeta m = (BookMeta) book.getItemMeta();
				p.sendMessage(ChatColor.stripColor(m.getPage(Integer.parseInt(args[0]))));
			} catch (Exception e) {
				sender.sendMessage("§cError: " + e.toString());
			}
		}
		return false;
	}
}
