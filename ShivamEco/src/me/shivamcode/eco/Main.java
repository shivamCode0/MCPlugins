package me.shivamcode.eco;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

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

	public boolean onCommand(CommandSender s, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("votes")) {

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
