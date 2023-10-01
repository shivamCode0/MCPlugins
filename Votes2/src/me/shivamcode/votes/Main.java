package me.shivamcode.votes;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import com.vexsoftware.votifier.model.VotifierEvent;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class Main extends JavaPlugin implements Listener {

	private SettingsManager sm;
	private Util u;
	private VaultEcon vaultEcon;

	private Map<String, Integer> vcd = new ConcurrentHashMap<String, Integer>();

	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this, "playerdata", "daily");
		u = Util.getInstance();
		u.setup(this);
		vaultEcon = new VaultEcon(this);
		Bukkit.getLogger().info("Enabled Votes");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

		new BukkitRunnable() {
			@Override
			public void run() {
				vcd.replaceAll((k, v) -> v.intValue() - 1);
				vcd.entrySet().removeIf(e -> e.getValue() <= 0);
			}
		}.runTaskTimerAsynchronously(this, 20L, 20L);
	}

	@EventHandler
	public void on(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		new BukkitRunnable() {
			@Override
			public void run() {
				if (p.isOnline()) {
					if (!(p.getStatistic(Statistic.PLAY_ONE_MINUTE) > 20 * 60 * 60 * 2)) return;
					String day = new SimpleDateFormat("MM-dd-yyyy").format(Calendar.getInstance().getTime());
					String temp = p.getName().replace('.', '-').toLowerCase() + "." + day;
					int i = sm.get("daily").getInt(temp, 0);
					if (i == 0) p.sendMessage(
							"§b[§6Server §b-> §6me§b] §rHey, it looks like you haven't voted today. Although it is optional, voting really helps out the server by bringing new players. If you wouldn't mind, please use /vote :)");
				}

			}
		}.runTaskLater(this, 4 * 60 * 20);
	}

	@SuppressWarnings({ "unused", "deprecation" })
	@EventHandler
	public void on(VotifierEvent e) {
		var v = e.getVote();
		var pName = v.getUsername().trim();
		var cause = v.getServiceName();
		String causeID = cause.toString().toLowerCase().replace('.', '暕');
//		var map = new HashMap<String, Integer>(u.getPlayerMap(pName));
//
//		map.put(causeID, map.getOrDefault(causeID, 0) + 1);
//		sm.get("playerdata").getConfigurationSection("player-votes").set(pName.toLowerCase().replace('.', '暕'), -1);
//		sm.get("playerdata").getConfigurationSection("player-votes").set(pName.toLowerCase().replace('.', '暕'), map);
//		sm.save("playerdata");
//		sm.reload("playerdata");

		var op = Bukkit.getOfflinePlayer(pName);
		if (op.getPlayer() != null) {
			String u = op.getPlayer().getUniqueId().toString();
			var cs = sm.get("playerdata").getConfigurationSection("player-votes");
			int old = cs.getInt(u, 0);
			cs.set(u, old + 1);
		} else {
			var cs = sm.get("playerdata").getConfigurationSection("player-votes-username");
			int old = cs.getInt(pName, 0);
			cs.set(pName, old + 1);
		}
		sm.save("playerdata");

		String day = new SimpleDateFormat("MM-dd-yyyy").format(Calendar.getInstance().getTime());
		String temp = pName.replace('.', '-').toLowerCase() + "." + day;
		sm.get("daily").set(temp, sm.get("daily").getInt(temp, 0) + 1);
		sm.save("daily");

		int tokens = 3;

		var a = Arrays.asList(10, 8, 7, 7, 5, 5, 5);
		var dailyAlready = sm.get("daily").getInt(temp, 0);

		if (dailyAlready > 0) dailyAlready--;

		if (a.size() > dailyAlready) tokens = a.get(dailyAlready);

		Player p = Bukkit.getPlayer(pName);

		VaultEcon.getEconomy().depositPlayer(pName, tokens);

		if (dailyAlready == 0 && p != null) {
			getServer().dispatchCommand(getServer().getConsoleSender(),
					"excellentcrates key give " + p.getName() + " vote_key 1");
		}

		var c = ((p == null ? Component.text().content(pName) : Component.text().append(p.displayName()))
				.append(Component.space())
				.append(gradient("has voted on", TextColor.fromCSSHexString("#6AFB8A"),
						TextColor.fromCSSHexString("#FDD17D")))
				.append(Component.space()).append(Component.text(cause).color(TextColor.fromCSSHexString("#b833ff")))
				.append(Component.text(" and has recieved "))
				.append(Component.text("" + tokens + " tokens" + (dailyAlready == 0 ? " and a Vote Crate Key" : ""))
						.color(TextColor.color(0xDF87FF)))
				.append(Component.text("!")).build());

		if (!vcd.containsKey(pName)) {
			Bukkit.broadcast(c);
			vcd.put(pName, 120);
		} else if (p != null) p.sendMessage(c);

	}

//	private void print(Component c) {
//		Player p = Bukkit.getPlayer("shivamCode");
//		if (p == null)
//			Bukkit.getServer().getLogger().info(c.toString());
//		else p.sendMessage(c);
//	}

	public boolean onCommand(CommandSender s, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("votes")) {
			if (args.length == 0) {
				if (s instanceof Player) u.sendVoteInfo(s, (Player) s);
				else s.sendMessage("§cUsage: /votes <player>");

			} else if (args.length == 1) {
				if (!s.hasPermission("votes.others")) {
					if (s instanceof Player) u.sendVoteInfo(s, (Player) s);
					else s.sendMessage("§cYou don't have permission to view other players' votes.");
				} else {
					Player p = null;
					try {
						p = Bukkit.getPlayer(args[0]);
					} catch (Exception e) {
						s.sendMessage("§cThat player could not be found.");
					}
					if (p != null) u.sendVoteInfo(s, p);
					else s.sendMessage("§cThat player could not be found.");
				}
			} else if (args.length > 1) s.sendMessage("§cUsage: /votes <player>");
		} else if (cmd.getName().equalsIgnoreCase("setupfiletest")) {
			if (args.length != 1) {
				s.sendMessage("a");
				return true;
			} else {
				sm.setup(this, args[0]);
				s.sendMessage("done");
			}
		} else if (cmd.getName().equalsIgnoreCase("vote")) {
			String pname = null;
			if (s instanceof Player) pname = ((Player) s).getName();
			String url = pname == null ? "https://mc.shivamgames.ga/vote"
					: "https://mc.shivamgames.ga/viewvotes?u=" + pname;

			var c = Component.text().content("Thank you for supporting the server!")
					.color(TextColor.fromCSSHexString("#ff00a2")).append(Component.newline())
					.append(Component.text("To vote, go to "))
					.append(Component.text("mc.shivamgames.ga/vote (Click here)").clickEvent(ClickEvent.openUrl(url))
							.hoverEvent(HoverEvent.showText(Component.text().content("Open ")
									.append(Component.text(url).decorate(TextDecoration.ITALIC)).asComponent()))
							.color(TextColor.fromCSSHexString("#cbf542")))
					.append(Component.text("."));
			s.sendMessage(c);
		}
		return true;
	}

	public static Component gradient(String s, TextColor t1, TextColor t2, TextDecoration... decor) {
		var c = Component.text();
		String[] str = s.split("");
		for (int i = 0; i < str.length; i++)
			c.append(Component.text(str[i]).color(TextColor.lerp(((float) i) / ((float) str.length - 1), t1, t2)));
		return c.build().decorate(decor);

	}
}
