package me.shivamcode.uniqueranks;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public String version = "0.0.0";

	private SettingsManager sm;

	@Override
	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this);
		version = getDescription().getVersion();
//		getConfig().options().copyDefaults(true);
//		saveDefaultConfig();
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void on(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		p.setPlayerListName(Util.getFullDName(p));
	}

	@EventHandler
	public void on(AsyncPlayerChatEvent e) {
		Player p = e.getPlayer();
		String prefix = Util.getPrefix(p);

		String playerFullDName = Util.getFullDName(p);
		String playerFullNName = prefix == null ? p.getName() : prefix + " " + p.getName();

		p.setPlayerListName(playerFullDName);

		String oldFormat = e.getFormat();
		String newFormat = "";
		if (oldFormat.contains(p.getDisplayName()))
			newFormat = StringUtils.replaceOnce(oldFormat, p.getDisplayName(), playerFullDName);
		else if (oldFormat.contains(p.getName()))
			newFormat = StringUtils.replaceOnce(oldFormat, p.getName(), playerFullNName);
		else if (oldFormat.contains("%s"))
			newFormat = StringUtils.replaceOnce(oldFormat, "%s", prefix == null ? "%s" : prefix + " %s");
		else if (oldFormat.contains("%1$s"))
			newFormat = StringUtils.replaceOnce(oldFormat, "%1$s", prefix == null ? "%1$s" : prefix + " %1$s");

		e.setFormat(newFormat);

	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("uniqueranks")) {
			if (args.length == 1 && args[0].equalsIgnoreCase("list")) {
				listranksCommand(sender);
				return true;
			} else if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
				sm.reloadConfig();
				sm.reloadData();
				sender.sendMessage("§aUniqueRanks " + version + ": Config/data reloaded!");
				return true;
			}
			sender.sendMessage("§2------- UniqueRanks " + version + " -------");
			sender.sendMessage("§b/uniqueranks §7§o - View this help menu");
			sender.sendMessage("§b/createrank <rank> <prefix> §7§o - Create a rank");
			sender.sendMessage("§b/setrank <player> <rank> §7§o - Set a player's rank");
			sender.sendMessage("§b/listranks §7§o - List ranks");
			sender.sendMessage("§b/setprefix <rank> <prefix> §7§o - Set a rank's prefix");
			sender.sendMessage("§b/deleterank <rank> §7§o - Delete a rank");
			sender.sendMessage("§b/rluniqueranks §7§o - Reload UniqueRanks config/data");
			sender.sendMessage("§3Made by shivamCode");
			sender.sendMessage("§2------------------------------");
		} else if (cmd.getName().equalsIgnoreCase("createrank")) {
			if (args.length < 2)
				sender.sendMessage("§cUsage: /createrank <rank> <prefix>");
			else {
				String rankName = args[0];

				if (!StringUtils.isAlphanumeric(rankName)) {
					sender.sendMessage("§cThe rank name must be alphanumeric!");
					return true;
				}

				String prefix = ChatColor.translateAlternateColorCodes('&',
						StringUtils.join(args, " ", 1, args.length));
				if (Util.rankExists(rankName))
					sender.sendMessage("§cThere is already a rank with that name!");
				else {
					Util.createRank(rankName, prefix);
					sender.sendMessage("§aCreated rank §f" + rankName + "§a with prefix §r" + prefix);
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("deleterank")) {
			if (args.length != 1)
				sender.sendMessage("§cUsage: /deleterank <rank>");
			else {
				String rankName = args[0];

				if (!Util.rankExists(rankName))
					sender.sendMessage("§cThere is no rank with that name!");
				else {
					Util.deleteRank(rankName);
					sender.sendMessage("§aRank §f" + rankName + "§a was deleted!");
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("setprefix")) {
			if (args.length < 2)
				sender.sendMessage("§cUsage: /setprefix <rank> <prefix>");
			else {
				String rankName = args[0];

				String prefix = ChatColor.translateAlternateColorCodes('&',
						StringUtils.join(args, " ", 1, args.length));
				if (!Util.rankExists(rankName))
					sender.sendMessage("§cThere is no rank with that name!");
				else {
					Util.setPrefix(rankName, prefix);
					sender.sendMessage("§aChanged rank §f" + rankName + "§a prefix to §r" + prefix);
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("listranks"))
			listranksCommand(sender);
		else if (cmd.getName().equalsIgnoreCase("setrank")) {
			if (args.length < 2)
				sender.sendMessage("§cUsage: /setrank <player> <rank>");
			else {
				String playerName = args[0];
				String rankName = args[1];

				if (Util.rankExists(rankName))
					try {
						Player t = Bukkit.getPlayerExact(playerName);
						Util.setRank(t, rankName);
						sender.sendMessage("§aSet!");
					} catch (Exception e) {
						sender.sendMessage(
								"§cThat player could not be found! You must use exact player names with this command.");
					}
				else {
					sender.sendMessage("§cRank " + rankName + " does not exist!");
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("rluniqueranks")) {
			sm.reloadConfig();
			sm.reloadData();
			sender.sendMessage("§aUniqueRanks " + version + ": Config/data reloaded!");
		}
		return true;
	}

	private void listranksCommand(CommandSender sender) {
		List<String> ranks = Util.listRanks();
		if (ranks.size() < 1)
			sender.sendMessage("§bThere are no ranks yet! Create one using /createrank");
		else {
			sender.sendMessage("§2Ranks:");
			for (String r : ranks) sender.sendMessage("  " + r + " §7- §r" + Util.getPrefix(r));
		}

	}

	@Override
	public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
		if (cmd.getName().equalsIgnoreCase("setrank")) {
			if (args.length == 2) {
				List<String> arguments = Util.listRanks();
				return arguments;
			}
		} else if (cmd.getName().equalsIgnoreCase("createrank")) {
			if (args.length == 2) {
				List<String> ranks = Util.listRanks();
				return ranks.stream().map(r -> Util.getPrefix(r).replace('§', '&')).collect(Collectors.toList());
			}
		} else if (cmd.getName().equalsIgnoreCase("setprefix")) {
			if (args.length == 1) {
				List<String> ranks = Util.listRanks();
				return ranks;
			} else if (args.length == 2) {
				List<String> ranks = Util.listRanks();
				return ranks.stream().map(r -> Util.getPrefix(r).replace('§', '&')).collect(Collectors.toList());
			}
		} else if (cmd.getName().equalsIgnoreCase("deleterank")) {
			if (args.length == 1) {
				List<String> ranks = Util.listRanks();
				return ranks;
			}
		}
		return null;
	}
}