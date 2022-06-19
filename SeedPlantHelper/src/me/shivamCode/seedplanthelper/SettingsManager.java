package me.shivamCode.seedplanthelper;

import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;

public class SettingsManager {
	
	private SettingsManager() {}
	private static SettingsManager instance = new SettingsManager();
	public static SettingsManager getInstance() { return instance; }
	private Plugin p;
	private FileConfiguration config, data/*, blockedwords, servers, votes*/;
	private File cfile, dfile/*, bfile, sfile, vfile*/;
	public void setup(Plugin p) {
		p.saveDefaultConfig();
		cfile = new File(p.getDataFolder(), "config.yml");
		dfile = new File(p.getDataFolder(), "data.yml");
//		bfile = new File(p.getDataFolder(), "blockedwords.yml");
//		sfile = new File(p.getDataFolder(), "servers.yml");
//		vfile = new File(p.getDataFolder(), "votes.yml");
//		if(!dfile.exists()) { try { dfile.createNewFile(); } catch ( Exception e) { Bukkit.getServer().getLogger().severe("Could not create data.yml"); } }
//		if(!bfile.exists()) { try { bfile.createNewFile(); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not create blockedwords.yml"); } }
//		if(!sfile.exists()) { try { sfile.createNewFile(); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not create servers.yml"); } }
//		if(!vfile.exists()) { try { vfile.createNewFile(); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not create votes.yml"); } }
		
		config = YamlConfiguration.loadConfiguration(cfile);
		data = YamlConfiguration.loadConfiguration(dfile);
//		servers = YamlConfiguration.loadConfiguration(sfile);
//		blockedwords = YamlConfiguration.loadConfiguration(bfile);
//		votes = YamlConfiguration.loadConfiguration(vfile);
		
		data.options().copyDefaults(true);
		saveData();
//		blockedwords.options().copyDefaults(true);
//		saveBlockedWords();
//		servers.options().copyDefaults(true);
//		saveBlockedWords();
//		votes.options().copyDefaults(true);
//		saveVotes();
	}
	public FileConfiguration getConfig() { return config; }
	public void saveConfig() { try { config.save(cfile); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not save config.yml"); } }
	public void reloadConfig() { config = YamlConfiguration.loadConfiguration(cfile); }
	
	public FileConfiguration getData() { return data; }
	public void saveData() { try { data.save(dfile); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not save data.yml"); } }
	public void reloadData() { data = YamlConfiguration.loadConfiguration(dfile); }
	
//	public FileConfiguration getBlockedWords() { return blockedwords; }
//	public void saveBlockedWords() { try { blockedwords.save(bfile); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not save blockedwords.yml"); } }
//	public void reloadBlockedWords() { blockedwords = YamlConfiguration.loadConfiguration(bfile); }
//	
//	public FileConfiguration getServers() { return servers; }
//	public void saveServers() { try { servers.save(sfile); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not save servers.yml"); } }
//	public void reloadServers() { servers = YamlConfiguration.loadConfiguration(sfile); }
//	
//	public FileConfiguration getVotes() { return votes; }
//	public void saveVotes() { try { votes.save(vfile); } catch (Exception e) { Bukkit.getServer().getLogger().severe("Could not save votes.yml"); } }
//	public void reloadVotes() { votes = YamlConfiguration.loadConfiguration(vfile); }
	
	public PluginDescriptionFile getDescription() { return p.getDescription(); }
}
