package me.shivamCode.textinput;

import java.util.Arrays;

import org.apache.commons.lang.StringUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import net.md_5.bungee.api.ChatColor;
import net.wesjd.anvilgui.AnvilGUI;

public class Main extends JavaPlugin implements Listener {

	public void onEnable() {

	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
//		if (cmd.getName().equalsIgnoreCase("textinput")) {
//			List<String> placeholderNames = new ArrayList<String>();
//
//			String customCMD = "";
//
//			for (int i = 0; i < args.length; i++) {
//				String arg = args[i];
//				if (arg.equals("$cmd")) {
//					customCMD = StringUtils.join(Arrays.asList(args).subList(i + 1, args.length).toArray(new String[0]),
//							' ');
//					break;
//				} else placeholderNames.add(ChatColor.translateAlternateColorCodes('&', arg.replaceAll("\\s", " ")));
//
//			}
//
//			Pattern pattern = Pattern.compile("\\{\\{\\d+\\}\\}");
//			int amt = (int) pattern.matcher(customCMD).results().count();
//			for (int i = 0; i < amt; i++) {
//				ItemStack is = new ItemStack(Material.PAPER);
//				is.addEnchantment(Enchantment.ARROW_INFINITE, 1);
//				ItemMeta im = is.getItemMeta();
//				im.addItemFlags(ItemFlag.HIDE_ENCHANTS);
//				im.setDisplayName("§fEnter §r" + placeholderNames.get(i));
//				is.setItemMeta(im);
//
//				AnvilGUI.Builder b = new AnvilGUI.Builder();
//				b.itemLeft(is);
//			}
//		}
//		return false;
//	}
		if (cmd.getName().equalsIgnoreCase("textinput")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("§cYou must be a player to use this!");
				return false;
			}

			Player p = (Player) sender;
			if (args.length < 3) {
				p.sendMessage("§cUsage: /textinput <fieldname> <placeholdername> <...command>");
				p.sendMessage("§cExample: /textinput &aWarp\\sID WARPID warp {{WARPID}}");
				return false;
			}

			String fieldName = (ChatColor.translateAlternateColorCodes('&', args[0].replaceAll("\\\\s", " ")));
			String placeholderName = args[1];
			String customCMD = StringUtils.join(Arrays.asList(args).subList(2, args.length), ' ');

//			p.sendMessage("fieldName: " + fieldName);
//			p.sendMessage("placeholderName: " + placeholderName);
//			p.sendMessage("customCMD: " + customCMD);

			ItemStack is = new ItemStack(Material.PAPER);
			is.addUnsafeEnchantment(Enchantment.ARROW_INFINITE, 1);
			ItemMeta im = is.getItemMeta();
			im.addItemFlags(ItemFlag.HIDE_ENCHANTS);
			im.setDisplayName("§fEnter §r" + fieldName);
			is.setItemMeta(im);

			AnvilGUI.Builder b = new AnvilGUI.Builder();

			b.plugin(this);
			b.text("§r");
			b.title("§fEnter §r" + fieldName);
			b.itemLeft(is);
			b.onComplete((player, text) -> {
				p.performCommand(customCMD.replace("{{" + placeholderName + "}}", ChatColor.stripColor(text)));
				return AnvilGUI.Response.close();
			});
			b.open(p);
		} else if (cmd.getName().equalsIgnoreCase("commanddelay")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("§cYou must be a player to use this!");
				return false;
			}

			Player p = (Player) sender;
			if (args.length < 2) {
				p.sendMessage("§cUsage: /commanddelay <delay in ticks> <...command>");
				p.sendMessage("§cExample: /commanddelay 30 warp hub");
				return false;
			}
			int ticksDelay = 0;

			try {
				ticksDelay = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				p.sendMessage("That is not a valid integer. Use /commanddelay to view usage.");
				return false;
			}
			if (ticksDelay > 400) {
				p.sendMessage("Delay must be less than 400 ticks. Use /commanddelay to view usage.");
				return false;
			}
			String customCMD = StringUtils.join(Arrays.asList(args).subList(1, args.length), ' ');
			Bukkit.getScheduler().scheduleSyncDelayedTask(this, () -> p.performCommand(customCMD), ticksDelay);
		}
		return false;
	}

}
