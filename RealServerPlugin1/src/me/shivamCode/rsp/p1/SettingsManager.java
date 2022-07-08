package me.shivamCode.rsp.p1;

import java.io.File;
import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;

public class SettingsManager {

	private SettingsManager() {
	}

	private static SettingsManager instance = new SettingsManager();

	public static SettingsManager getInstance() {
		return instance;
	}

	private Plugin p;
	private HashMap<String, FileConfiguration> fileConfs = new HashMap<String, FileConfiguration>();
	private HashMap<String, File> files = new HashMap<String, File>();

	public void setup(Plugin p, String... filesToInit) {
		for (String fileName : filesToInit) {
			File file = new File(p.getDataFolder(), fileName + ".yml");
			if (!file.exists()) {
				try {
					file.createNewFile();
				} catch (Exception e) {
					Bukkit.getServer().getLogger().severe("Could not create " + fileName + ".yml");
					e.printStackTrace();
				}
			}
			var fileConf = YamlConfiguration.loadConfiguration(file);

			files.put(fileName, file);
			fileConfs.put(fileName, fileConf);

			fileConf.options().copyDefaults(true);
			save(fileName);
		}

	}

	public FileConfiguration get(String fileName) {
		return fileConfs.get(fileName);
	}

	public void save(String fileName) {
		try {
			fileConfs.get(fileName).save(files.get(fileName));
		} catch (Exception e) {
			Bukkit.getServer().getLogger().severe("Could not save " + fileName + ".yml");
		}
	}

	public void reload(String fileName) {
		fileConfs.put(fileName, YamlConfiguration.loadConfiguration(files.get(fileName)));
	}

	public PluginDescriptionFile getDescription() {
		return p.getDescription();
	}
}
