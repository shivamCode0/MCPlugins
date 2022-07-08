package me.shivamCode.tips;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import me.clip.placeholderapi.PlaceholderAPI;
import net.md_5.bungee.api.ChatColor;

public class Main extends JavaPlugin implements Listener {

	private SettingsManager sm;
	private String tipPrefix = "§6§lTIP! §r";

	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this, "tips", "playerdata");
		Bukkit.getLogger().info("Enabled rsp 2");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

//	@EventHandler public void on(AsyncPlayerChatEvent e) {
//		e.get
//	}

	public void onDisable() {
//		sm.saveAll();
	}

	public boolean onCommand(CommandSender s, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("tip")) {
			if (s instanceof Player)
				tip((Player) s);
			else s.sendMessage(getRandomTip());
		} else if (cmd.getName().equalsIgnoreCase("tipall")) {
			var indices = convert(sm.get("playerdata").getConfigurationSection("player-tip-indices").getValues(false));
			List<String> tipMessages = sm.get("tips").getStringList("tip-messages");
			for (var p : Bukkit.getOnlinePlayers()) {
				String id = p.getUniqueId().toString();
				int i = indices.getOrDefault(id, 0);
				i %= tipMessages.size();
				p.sendMessage(tipPrefix + formatTip(p, tipMessages.get(i)));
				indices.put(id, i + 1);
			}
			sm.get("playerdata").set("player-tip-indices", null);
			sm.get("playerdata").createSection("player-tip-indices", indices);
			sm.save("playerdata");
			s.sendMessage("§aTipped all online players");
		} else if (cmd.getName().equalsIgnoreCase("tipsreload")) {
			sm.reloadAll();
			s.sendMessage("§aTips reloaded");
		}
		return true;
	}

	public void tip(Player p) {
		var indices = sm.get("playerdata").getConfigurationSection("player-tip-indices");
		int i = indices.getInt(p.getUniqueId().toString());
		List<String> tipMessages = sm.get("tips").getStringList("tip-messages");
		i %= tipMessages.size();
		p.sendMessage(tipPrefix + formatTip(p, tipMessages.get(i)));
		indices.set(p.getUniqueId().toString(), i + 1);
		sm.save("playerdata");
	}

	public String getRandomTip() {
		List<String> tipMessages = sm.get("tips").getStringList("tip-messages");
		return tipPrefix + getRandomElement(tipMessages);
	}

//	public void sendUsage(CommandSender p) {
//
//		p.sendMessage((String[]) Arrays.asList( //
//				"§a" + StringUtils.repeat("-", 20), //
//				"§lTips", //
//				"/tipsconf reload", //
//				"/tipsconf add"
//				"§a" + StringUtils.repeat("-", 20)) //
//				.toArray());
//
//	}

	public Map<String, Integer> convert(Map<String, Object> map) {
		Map<String, Integer> result = new HashMap<String, Integer>();
		for (Map.Entry<String, Object> entry : map.entrySet()) result.put(entry.getKey(), (int) entry.getValue());
		return result;
	}

	public <T> T getRandomElement(List<T> list) {
		return list.get(new Random().nextInt(list.size()));
	}

	public String formatTip(Player p, String s) {
		return PlaceholderAPI.setPlaceholders(p, ChatColor.translateAlternateColorCodes('&', s));
	}
}
