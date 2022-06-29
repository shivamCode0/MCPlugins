package me.shivamCode.rtp;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import io.papermc.lib.PaperLib;

public class Main extends JavaPlugin implements Listener {

	private Util u;

	public void onEnable() {
		PaperLib.suggestPaper(this);
		u = new Util(this);
	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("rtp")) {
			if (args.length == 0) {
				if (sender instanceof Player) {
					Player p = (Player) sender;
					u.rtp(p, 0, 10, true, !sender.hasPermission("randomtp.nocooldown"));
				} else sender.sendMessage(ChatColor.RED + "Only players can teleport themselves! Usage: /rtp [player]");
			}
			if (args.length == 1) {
				if (sender.isOp()) {
					try {
						Player t = Bukkit.getPlayer(args[0]);
						u.rtp(t, 0, 10, true, false);
						sender.sendMessage("§8[§bRandomTP§8] §bYou randomly teleported " + t.getDisplayName());
					} catch (Exception e) {
						sender.sendMessage(ChatColor.RED + "An error occured while finding player '" + args[0] + "'");
					}
				} else sender.sendMessage(ChatColor.RED + "Usage: /rtp");
			}
		}
		return false;
	}

}
