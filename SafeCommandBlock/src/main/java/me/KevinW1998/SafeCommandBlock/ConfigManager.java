/*
 * Decompiled with CFR 0.137.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.FileConfigurationOptions
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.plugin.java.JavaPlugin
 */
package me.KevinW1998.SafeCommandBlock;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import me.KevinW1998.SafeCommandBlock.SafeCommandUtils;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.FileConfigurationOptions;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class ConfigManager {
    public File FilterConfig;
    public FileConfiguration FilterConfigYml;
    public boolean isBlacklist;
    public boolean hasWorldWhitelist;
    public List<String> Filter;
    public List<String> FilterWorlds;
    private JavaPlugin plugin;

    public ConfigManager(JavaPlugin pl) {
        this.plugin = pl;
    }

    public void rl() {
        this.plugin.getConfig().options().copyDefaults(true);
        this.plugin.saveConfig();
        this.isBlacklist = this.plugin.getConfig().getBoolean("blacklistmode");
        this.hasWorldWhitelist = this.plugin.getConfig().getBoolean("whitelistworld");
        try {
            this.manageFilter();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void manageFilter() throws Exception {
        File FilterConfig = new File(this.plugin.getDataFolder(), "filter.yml");
        if (!FilterConfig.exists()) {
            FilterConfig.getParentFile().mkdirs();
            SafeCommandUtils.copy(this.plugin.getResource("filter.yml"), FilterConfig);
        }
        this.FilterConfigYml = new YamlConfiguration();
        this.FilterConfigYml.load(FilterConfig);
        this.Filter = this.isBlacklist ? this.FilterConfigYml.getStringList("blacklist") : this.FilterConfigYml.getStringList("whitelist");
        this.FilterWorlds = this.hasWorldWhitelist ? this.FilterConfigYml.getStringList("worlds") : new ArrayList<String>();
    }
}

