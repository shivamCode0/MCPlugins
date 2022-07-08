package me.shivamcode.votes;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import com.vexsoftware.votifier.model.VotifierEvent;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class Main extends JavaPlugin implements Listener {

	private SettingsManager sm;
	private Util u;

	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this, "playerdata");
		u = Util.getInstance();
		u.setup(this);
		Bukkit.getLogger().info("Enabled Votes");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void on(VotifierEvent e) {
		var v = e.getVote();
		var pName = v.getUsername();
		var cause = v.getServiceName();
		String causeID = cause.toString().toLowerCase().replace('.', '暕');
		var map = new HashMap<String, Integer>(u.getPlayerMap(pName));

		map.put(causeID, map.getOrDefault(causeID, 0) + 1);
		sm.get("playerdata").getConfigurationSection("player-votes").set(pName.toLowerCase().replace('.', '暕'), map);
		sm.save("playerdata");
		sm.reload("playerdata");

		Bukkit.broadcast(Component.text().content(pName).append(Component.space())
				.append(gradient("has voted for the server on", TextColor.fromCSSHexString("#6AFB8A"),
						TextColor.fromCSSHexString("#FDD17D")))
				.append(Component.space()).append(Component.text(cause).color(TextColor.fromCSSHexString("#b833ff")))
				.append(Component.text("!")).build());
	}

	public boolean onCommand(CommandSender s, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("votes")) {
			if (args.length == 0) {
				if (s instanceof Player)
					u.sendVoteInfo(s, (Player) s);
				else s.sendMessage("§cUsage: /votes <player>");

			} else if (args.length == 1) {
				if (!s.hasPermission("votes.others")) {
					if (s instanceof Player)
						u.sendVoteInfo(s, (Player) s);
					else s.sendMessage("§cYou don't have permission to view other players' votes.");
				} else {
					Player p = null;
					try {
						p = Bukkit.getPlayer(args[0]);
					} catch (Exception e) {
						s.sendMessage("§cThat player could not be found.");
					}
					if (p != null)
						u.sendVoteInfo(s, p);
					else s.sendMessage("§cThat player could not be found.");
				}
			} else if (args.length > 1) s.sendMessage("§cUsage: /votes <player>");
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
