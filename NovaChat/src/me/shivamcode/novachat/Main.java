package me.shivamcode.novachat;

import java.nio.file.Paths;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public String version = "0.0.0";
	private Settings.Config config, data;

	@Override
	public void onEnable() {
		version = getDescription().getVersion();

		Settings.setup(this);
		config = Settings.getConfig("config");
		data = Settings.getConfig("data");

		AIClassifier.setup(Paths.get(this.getDataFolder().getAbsolutePath(), "onnx").toString());

		Bukkit.getPluginManager().registerEvents(new Events(this), this);

	}

	@Override
	public void onDisable() {
		// Clean up the Llama model when the plugin is disabled
		LlamaInference.close();
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		switch (cmd.getName().toLowerCase()) {
		case "novachat":
			if (args.length == 0) sender.sendMessage(ChatColor.GOLD + "Novachat v" + version);
			else sender.sendMessage(ChatColor.RED + "Usage: /novachat");
			break;
		case "nquery":
			if (args.length == 0) {
				sender.sendMessage(ChatColor.RED + "Usage: /nquery <message>");
				return true;
			}
			String message = String.join(" ", args);
//         Use this   LlamaInference.ask(message)
			// tell user message is sent
			sender.sendMessage(ChatColor.GREEN + "Message sent to Llama: " + message);
			String result = AIClassifier.classifyText(message);
			sender.sendMessage(ChatColor.GREEN + "Result: " + result);
		}
		return true;
	}

	@Override
	public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {

		return null;
	}
}