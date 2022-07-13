package me.shivamcode.votes;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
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

	private Plugin p = null;
	private HashMap<String, FileConfiguration> fileConfs = new HashMap<String, FileConfiguration>();
	private HashMap<String, File> files = new HashMap<String, File>();

	public void setup(Plugin p, String... filesToInit) {
		if (this.p == null) this.p = p;
		for (String fileName : filesToInit) {
			File folder = null;
			if (fileName.contains("/")) {
				var a = fileName.split(Pattern.quote("/"));
				fileName = a[a.length - 1];
				var b = new ArrayList<>(Arrays.asList(a));
				b.remove(b.size() - 1);
				folder = p.getDataFolder().toPath().resolve(StringUtils.join(b.toArray(), '/')).toFile();
			} else folder = p.getDataFolder();
			File file = new File(folder, fileName + ".yml");
			if (!file.exists()) {
				try {
					FileUtils.createParentDirectories(file);
					var resource = p.getResource(fileName + ".yml");
					if (resource != null) {
						Bukkit.getLogger().info("Copying default " + fileName + ".yml");
						FileUtils.copyInputStreamToFile(resource, file);
					} else {
						Bukkit.getLogger().info("Creating file at " + file.getAbsolutePath());
						file.createNewFile();
					}
				} catch (Exception e) {
					Bukkit.getServer().getLogger().severe("Could not create " + fileName + ".yml");
					e.printStackTrace();
				}
			}
			var fileConf = YamlConfiguration.loadConfiguration(file);

			files.put(fileName, file);
			fileConfs.put(fileName, fileConf);

			fileConf.options().copyDefaults(true);
//			fileConf.options().pathSeparator('⭐');
			save(fileName);
		}

	}

	public FileConfiguration get(String fileName) {
		return fileConfs.get(fileName);
	}

	public void saveOne(String fileName) {
		try {
			fileConfs.get(fileName).save(files.get(fileName));
		} catch (Exception e) {
			Bukkit.getServer().getLogger().severe("Could not save " + fileName + ".yml");
		}
	}

	public void save(String... fileNames) {
		for (String fileName : fileNames) saveOne(fileName);
	}

	public void saveAll() {
		for (String fileName : files.keySet()) saveOne(fileName);
	}

	public void reloadOne(String fileName) {
		fileConfs.put(fileName, YamlConfiguration.loadConfiguration(files.get(fileName)));
//		fileConfs.get(fileName).options().pathSeparator('⭐');
	}

	public void reload(String... fileNames) {
		for (String fileName : fileNames) reloadOne(fileName);
	}

	public void reloadAll() {
		for (String fileName : files.keySet()) reloadOne(fileName);
	}

	public PluginDescriptionFile getDescription() {
		return p.getDescription();
	}
}
