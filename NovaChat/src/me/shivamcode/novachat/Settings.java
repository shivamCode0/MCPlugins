package me.shivamcode.novachat;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class Settings {

	// Map to store Config instances by filename
	private static Map<String, Config> configs = new HashMap<>();
	private static JavaPlugin plugin; // Reference to the plugin

	// Setup method called in onEnable
	public static void setup(JavaPlugin pluginInstance) {
		plugin = pluginInstance;
	}

	// Get a configuration instance by file name
	public static Config getConfig(String name, long saveBufferMillis) {
		if (!configs.containsKey(name)) {
			configs.put(name, new Config(name + ".yml", saveBufferMillis));
		}
		return configs.get(name);
	}

	public static Config getConfig(String name) {
		return getConfig(name, 2000); // Default save buffer of 2 seconds
	}

	// Inner class that represents a config file
	public static class Config {
		private File configFile;
		private YamlConfiguration config;
		private boolean hasUnsavedChanges = false;
		private BukkitRunnable saveTask = null;
		private long saveBufferMillis;

		// Constructor
		public Config(String fileName, long saveBufferMillis) {
			this.configFile = new File(plugin.getDataFolder(), fileName);
			this.saveBufferMillis = saveBufferMillis;
			if (!configFile.exists()) {
				try {
					configFile.getParentFile().mkdirs();
					configFile.createNewFile();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			this.config = YamlConfiguration.loadConfiguration(configFile);
		}

		// Getters for various types
		public int getInt(String path) {
			return config.getInt(path);
		}

		public String getString(String path) {
			return config.getString(path);
		}

		public boolean getBoolean(String path) {
			return config.getBoolean(path);
		}

		// Setters for various types
		public void setInt(String path, int value) {
			config.set(path, value);
			markForSave();
		}

		public void setString(String path, String value) {
			config.set(path, value);
			markForSave();
		}

		public void setBoolean(String path, boolean value) {
			config.set(path, value);
			markForSave();
		}

		// Mark config for saving with a buffer to avoid frequent saves
		private void markForSave() {
			hasUnsavedChanges = true;

			if (saveTask != null && !saveTask.isCancelled()) {
				saveTask.cancel();
			}

			saveTask = new BukkitRunnable() {
				@Override
				public void run() {
					saveConfig();
				}
			};

			// Schedule save task after the buffer time
			saveTask.runTaskLaterAsynchronously(plugin, saveBufferMillis / 50); // 50ms = 1 tick
		}

		// Save the configuration to disk
		private void saveConfig() {
			if (hasUnsavedChanges) {
				try {
					config.save(configFile);
					hasUnsavedChanges = false;
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

		// Force immediate save
		public void saveNow() {
			saveConfig();
		}

		// Reload the config from the file
		public void reload() {
			config = YamlConfiguration.loadConfiguration(configFile);
		}
	}
}
