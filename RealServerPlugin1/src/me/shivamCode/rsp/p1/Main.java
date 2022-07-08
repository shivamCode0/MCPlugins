package me.shivamCode.rsp.p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerCommandSendEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.StringUtil;
import org.javatuples.Pair;

import me.shivamcode.deaths.DeathsAPI;
import me.shivamcode.votes.VotesAPI;

public class Main extends JavaPlugin implements Listener, TabCompleter {

	private me.shivamCode.rsp.p1.SettingsManager sm;
	private Menu menu;
	private Advancements advancements;

	private Map<Player, Pair<BossBar, Integer>> barMap = new HashMap<Player, Pair<BossBar, Integer>>();

	int temp_index = 0;
	String sName = "ShivamGames";

	@SuppressWarnings("deprecation")
	public void onEnable() {
		String a = getServer().getClass().getPackage().getName();
		String version = a.substring(a.lastIndexOf('.') + 1);
		Bukkit.getLogger().info(version);
		this.sm = SettingsManager.getInstance();
		sm.setup(this, "data", "commands");
		this.menu = new Menu(this);
		this.advancements = new Advancements(this);
		Bukkit.getLogger().info("Enabled rsp 1 v3");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		Bukkit.getServer().getPluginManager().registerEvents(menu, this);
		Bukkit.getServer().getPluginManager().registerEvents(advancements, this);

		new BukkitRunnable() {
			@Override
			public void run() {
				for (var p : Bukkit.getOnlinePlayers()) p.playerListName(p.displayName());
				for (var entry : barMap.entrySet()) {
					Player p = entry.getKey();
					BossBar b = entry.getValue().getValue0();
					int i = entry.getValue().getValue1();
					i++;

					String bTitle = "";

					switch (i) {
					case 0:
						bTitle = "§dWelcome to the §bShivamGames §dserver!";
						break;
					case 1:
						bTitle = "§eYou are playing on §9mc.shivamgames.ga";
						i = -1;
						break;
					}

					b.addPlayer(p);
					b.setTitle(bTitle);
					barMap.put(p, Pair.with(b, i));
				}
			}
		}.runTaskTimer(this, 10L, 100L);
		new BukkitRunnable() {
			@Override
			public void run() {
				temp_index++;
				temp_index %= sName.length();

				String sName2 = "§c§l" + sName.substring(0, temp_index) + "§r§e§l"
						+ sName.substring(temp_index, temp_index + 1) + "§r§c§l"
						+ sName.substring(temp_index + 1, sName.length());
				String title = "§bWelcome to the " + sName2 + " §r§bserver!";
//				BossBar b = Bukkit.createBossBar(title, BarColor.BLUE, BarStyle.SOLID);

				for (var p : Bukkit.getOnlinePlayers()) {
//					b.addPlayer(p);
//
//					b.addPlayer(p
					p.setPlayerListHeader(title);
					p.setPlayerListFooter("Ping: §a" + p.getPing() + "   §rDeath Count: §a" + DeathsAPI.getDeaths(p)
							+ "   §rVotes: §a" + VotesAPI.getVotes(p));
				}

			}
		}.runTaskTimer(this, 10L, 10L);
		getCommand("").setTabCompleter(this);
	}

	@EventHandler
	public void on(PlayerCommandSendEvent e) {
		Player p = e.getPlayer();
		if (p.isOp() || p.hasPermission("rsp.showallcommands")) return;

		List<String> l = sm.get("commands").getStringList("commands");
		if (l == null || l.size() == 0) return;

//		e.getCommands().removeIf(v -> !l.contains(v));
		e.getCommands().clear();
		e.getCommands().addAll(l);

//		Bukkit.getLogger().info(e.getCommands().toString());
	}

	@EventHandler
	public void on(PlayerCommandPreprocessEvent e) {
//		Bukkit.getLogger().info("a");
		Player p = e.getPlayer();
		if (p.isOp() || p.hasPermission("rsp.usebannedcmds")) return;
//		Bukkit.getLogger().info("a");
		String cmd = e.getMessage().split(" ", 2)[0].substring(1);
		boolean cancel = false;
		if (cmd.contains(":")) cancel = true;
		if (Arrays.asList("pl", "ver", "version").contains(cmd)) cancel = true;
		if (cancel) {
			e.setCancelled(true);
			p.sendMessage("Unknown command. Type \"/help\" for help.");
		}
	}

	@EventHandler
	public void on(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		if (!barMap.containsKey(p))
			barMap.put(p, Pair.with(Bukkit.createBossBar("", BarColor.BLUE, BarStyle.SOLID), 0));

	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("getmenu")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("You must be a player to use this.");
				return false;
			}
			menu.doStuff((Player) sender);
		} else if (cmd.getName().equalsIgnoreCase("addcmd")) {
			if (!sender.hasPermission("rsp.changecmd"))
				sender.sendMessage("§cPermission error");
			else if (args.length == 0)
				sender.sendMessage("§cUsage: /addcmd <cmd>");
			else {

				List<String> l = sm.get("commands").getStringList("commands");
				if (l == null)
					l = new ArrayList<String>();
				else l = new ArrayList<String>(l);

				if (l.contains(args[0]))
					sender.sendMessage("§cAlready added");
				else {
					l.add(args[0]);
					sm.get("commands").set("commands", l);
					sm.save("commands");
					sender.sendMessage("§aAdded '" + args[0] + "'");
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("removecmd")) {
			if (!sender.hasPermission("rsp.changecmd"))
				sender.sendMessage("§cPermission error");
			else if (args.length == 0)
				sender.sendMessage("§cUsage: /addcmd <cmd>");
			else {
				List<String> l = sm.get("commands").getStringList("commands");
				if (l == null)
					l = new ArrayList<String>();
				else l = new ArrayList<String>(l);

				if (!l.contains(args[0]))
					sender.sendMessage("§cNot added");
				else {
					l.remove(args[0]);
					sm.get("commands").set("commands", l);
					sm.save("commands");
					sender.sendMessage("§aRemoved '" + args[0] + "'");
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("listcmd")) {
			if (!sender.hasPermission("rsp.changecmd"))
				sender.sendMessage("§cPermission error");
			else {
				List<String> l = sm.get("commands").getStringList("commands");
				if (l == null || l.size() == 0)
					sender.sendMessage("Empty");
				else sender.sendMessage("Commands: " + String.join(", ", l));
			}
		} else if (cmd.getName().equalsIgnoreCase("reloadcmd")) {
			if (!sender.hasPermission("rsp.changecmd"))
				sender.sendMessage("§cPermission error");
			else {
				sm.reload("commands");
				sender.sendMessage("§aReloaded!");
			}
		}
		return false;
	}

	public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {

		List<String> l = sm.get("commands").getStringList("commands");
		if (l == null) return Arrays.asList("test123");

		final List<String> completions = new ArrayList<String>(l);
		// convert to list
		StringUtil.copyPartialMatches(args[0], l, completions);
		// copy matches of first argument from list (if first arg is 'm' will return
		// just 'minecraft')
		Collections.sort(completions);
		// you want to sort no?
		return completions;
	}
}
