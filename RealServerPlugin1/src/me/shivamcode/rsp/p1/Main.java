package me.shivamcode.rsp.p1;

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
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.StringUtil;
import org.javatuples.Pair;

import com.comphenix.protocol.ProtocolLibrary;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class Main extends JavaPlugin implements Listener, TabCompleter {

	private me.shivamcode.rsp.p1.SettingsManager sm;
	private Menu menu;
	private Advancements advancements;
	private VaultEcon vaultEcon;

	private Map<Player, Pair<BossBar, Integer>> barMap = new HashMap<Player, Pair<BossBar, Integer>>();

	int temp_index = 0;
	String sName = "ShivamGames";

	@SuppressWarnings("deprecation")
	public void onEnable() {
		var a343443 = new IncendiumFilter(this, ProtocolLibrary.getProtocolManager());
		String a = getServer().getClass().getPackage().getName();
		String version = a.substring(a.lastIndexOf('.') + 1);
		Bukkit.getLogger().info(version);
		this.sm = SettingsManager.getInstance();
		sm.setup(this, "data", "commands");
		this.menu = new Menu(this);
		this.advancements = new Advancements(this);
		this.vaultEcon = new VaultEcon(this);

		Bukkit.getLogger().info("Enabled rsp 1 v4");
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
//		new BukkitRunnable() {
//			@Override
//			public void run() {
//				temp_index++;
//				temp_index %= sName.length();
//
//				String sName2 = "§c§l" + sName.substring(0, temp_index) + "§r§e§l"
//						+ sName.substring(temp_index, temp_index + 1) + "§r§c§l"
//						+ sName.substring(temp_index + 1, sName.length());
//				String title = "§bWelcome to the " + sName2 + " §r§bserver!";
////				BossBar b = Bukkit.createBossBar(title, BarColor.BLUE, BarStyle.SOLID);
//
//				for (var p : Bukkit.getOnlinePlayers()) {
////					b.addPlayer(p);
////
////					b.addPlayer(p
//					p.setPlayerListHeader(title);
//					p.setPlayerListFooter("Tokens: §a" + Math.round(Math.floor(VaultEcon.getEconomy().getBalance(p)))
//							+ "   §rDeath Count: §a" + DeathsAPI.getDeaths(p));
//				}
//
//			}
//		}.runTaskTimer(this, 10L, 10L);

//		ProtocolManager manager = ProtocolLibrary.getProtocolManager();
//		manager.addPacketListener(new PacketAdapter(this, PacketType.Play.Server.PLAYER_INFO) {
//			@Override
//			public void onPacketSending(PacketEvent event) {
//				WrapperPlayServerPlayerInfo wrapper = new WrapperPlayServerPlayerInfo(event.getPacket());
//				Player target = event.getPlayer();
//				if (!target.getName().equals("shivamCode")) return;
//
//				List<PlayerInfoData> playerInfoDataList = wrapper.getData();
//
//				if (wrapper.getAction() != PlayerInfoAction.ADD_PLAYER) return;
//
//				List<PlayerInfoData> newPlayerInfoDataList = Lists.newArrayList();
//
//				for (PlayerInfoData playerInfoData : playerInfoDataList) {
//					Player player;
//
//					if (playerInfoData == null || playerInfoData.getProfile() == null
//							|| (player = Bukkit.getPlayer(playerInfoData.getProfile().getUUID())) == null
//							|| !player.isOnline()) {
//						newPlayerInfoDataList.add(playerInfoData);
//						continue;
//					}
//
//					WrappedGameProfile profile = playerInfoData.getProfile();
//
//					String newNick = player.getDisplayName();
//
//					newNick = newNick.substring(0, Math.min(newNick.length(), 16));
//
//					WrappedGameProfile newProfile = profile.withName(newNick);
//					newProfile.getProperties().putAll(profile.getProperties());
//
//					PlayerInfoData newPlayerInfoData = new PlayerInfoData(newProfile, playerInfoData.getPing(),
//							playerInfoData.getGameMode(), playerInfoData.getDisplayName());
//					newPlayerInfoDataList.add(newPlayerInfoData);
//				}
//
//				wrapper.setData(newPlayerInfoDataList);
//			}
//		});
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
				return true;
			}
			menu.doStuff((Player) sender);
		}
		if (cmd.getName().equalsIgnoreCase("map")) {
			String url = "https://mc.shivamgames.ga/map";

			var c = Component.text().content("The server map can show the whole overworld at a glance.")
					.color(TextColor.fromCSSHexString("#e1ff7d")).append(Component.newline())
					.append(Component.text("To view it, go to "))
					.append(Component.text("mc.shivamgames.ga/map (Click here)").clickEvent(ClickEvent.openUrl(url))
							.hoverEvent(HoverEvent.showText(Component.text().content("Open ")
									.append(Component.text(url).decorate(TextDecoration.ITALIC)).asComponent()))
							.color(TextColor.fromCSSHexString("#ff5d3d")))
					.append(Component.text("."));
			sender.sendMessage(c);
		} else if (cmd.getName().equalsIgnoreCase("toggleenchantshow")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("You must be a player to use this.");
				return true;
			}
			var p = (Player) sender;
			if (!p.hasPermission("rsp.enchanttoggle")) {
				p.sendMessage("§cNo permission!");
				return true;
			}
			ItemStack is = p.getInventory().getItemInMainHand();
			if (is == null) {
				p.sendMessage("Null item");
				return true;
			} else {
				ItemMeta im = is.getItemMeta();
				if (im.hasItemFlag(ItemFlag.HIDE_ENCHANTS)) im.removeItemFlags(ItemFlag.HIDE_ENCHANTS);
				else im.addItemFlags(ItemFlag.HIDE_ENCHANTS);
				is.setItemMeta(im);
				p.getInventory().setItemInMainHand(is.clone());
			}
		} else if (cmd.getName().equalsIgnoreCase("menu")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("You must be a player to use this.");
				return true;
			}
			((Player) sender).performCommand("cc open menu");
		} else if (cmd.getName().equalsIgnoreCase("tokens")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("You must be a player to use this.");
				return true;
			}
			Player p = (Player) sender;
			p.sendMessage(Component.text().color(TextColor.fromCSSHexString("#1fedbd")).content("You ")
					.append(Component.text(" have "))
					.append(Component.text("" + Math.round(Math.floor(VaultEcon.getEconomy().getBalance(p))))
							.color(TextColor.fromCSSHexString("#33ed1f")))
					.append(Component.text(" tokens.")).append(Component.newline()).append(Component
							.text("Here are some ways to get more:").color(TextColor.fromCSSHexString("#1fedbd"))));
			for (var s : Arrays.asList("Voting for the server using §6/vote", "Playing on the server",
					"More coming soon!"))
				p.sendMessage(" §7- §x§d§f§8§7§f§f" + s);
		} else if (cmd.getName().equalsIgnoreCase("addcmd")) {
			if (!sender.hasPermission("rsp.changecmd")) sender.sendMessage("§cPermission error");
			else if (args.length == 0) sender.sendMessage("§cUsage: /addcmd <cmd>");
			else {
				List<String> l = sm.get("commands").getStringList("commands");
				if (l == null) l = new ArrayList<String>();
				else l = new ArrayList<String>(l);

				if (l.contains(args[0])) sender.sendMessage("§cAlready added");
				else {
					l.add(args[0]);
					sm.get("commands").set("commands", l);
					sm.save("commands");
					sender.sendMessage("§aAdded '" + args[0] + "'");
					if (sender instanceof Player) ((Player) sender).updateCommands();
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("removecmd")) {
			if (!sender.hasPermission("rsp.changecmd")) sender.sendMessage("§cPermission error");
			else if (args.length == 0) sender.sendMessage("§cUsage: /addcmd <cmd>");
			else {
				List<String> l = sm.get("commands").getStringList("commands");
				if (l == null) l = new ArrayList<String>();
				else l = new ArrayList<String>(l);

				if (!l.contains(args[0])) sender.sendMessage("§cNot added");
				else {
					l.remove(args[0]);
					sm.get("commands").set("commands", l);
					sm.save("commands");
					sender.sendMessage("§aRemoved '" + args[0] + "'");
					if (sender instanceof Player) ((Player) sender).updateCommands();
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("listcmd")) {
			if (!sender.hasPermission("rsp.changecmd")) sender.sendMessage("§cPermission error");
			else {
				List<String> l = sm.get("commands").getStringList("commands");
				if (l == null || l.size() == 0) sender.sendMessage("Empty");
				else sender.sendMessage("Commands: " + String.join(", ", l));
			}
		} else if (cmd.getName().equalsIgnoreCase("reloadcmd")) {
			if (!sender.hasPermission("rsp.changecmd")) sender.sendMessage("§cPermission error");
			else {
				sm.reload("commands");
				sender.sendMessage("§aReloaded!");
				if (sender instanceof Player) ((Player) sender).updateCommands();
			}
		} else if (cmd.getName().equalsIgnoreCase("ecoinfo")) {
			if (!sender.hasPermission("rsp.ecoinfo")) sender.sendMessage("§cPermission error");
			else {
//				EcoSkillsAPI.getInstance().getSkillLevel(null, Skills.);
			}
		}
		return true;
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
