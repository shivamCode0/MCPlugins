package me.shivamcode.momk;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;

public class Main extends JavaPlugin implements Listener {
	
    private static Economy econ = null;
    public static Economy getEconomy() { return econ; }
    
    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        econ = rsp.getProvider();
        return econ != null;
    }
    @Override
    public void onEnable() {
        if (!setupEconomy()) {
            Bukkit.getServer().getLogger().severe(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getConfig().options().copyDefaults(true);
        saveDefaultConfig();
        Bukkit.getServer().getPluginManager().registerEvents(this, this);
    }
    @EventHandler
    public void onMobKill(EntityDeathEvent event) {
        try {
            Player p = (Player) event.getEntity().getKiller();
            if(getConfig().contains("moneyworlds." + p.getWorld().getName())) {
                double amount = getConfig().getDouble("moneyworlds." + p.getWorld().getName(), 0);
                EconomyResponse r = econ.depositPlayer(p, amount);
                if (r.transactionSuccess()) {
                    p.sendMessage(ChatColor.BLUE + "You have been paid $" + amount + " for killing a " + event.getEntityType().toString().toLowerCase());
                }
            }
        } catch (Exception e) {}
    }
    
    public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
    	if (cmd.getName().equalsIgnoreCase("buyxp")) {
    		Player p = (Player) sender;
    		String errorMessage = ChatColor.RED + "Buy xp for $" + getConfig().getDouble("xpworlds." + p.getWorld().getName(), 0) + " each";
    		String errorMessage2 = ChatColor.RED + "Usage: /buyxp <amount>";
    		if (args.length == 1) {
	    		try {
	                if(getConfig().contains("xpworlds." + p.getWorld().getName())) {
	                	int amount = Integer.parseInt(args[0]);
	                	if (amount > 0) {
		                    double cost = getConfig().getDouble("xpworlds." + p.getWorld().getName(), 0) * amount;
		                    EconomyResponse r = getEconomy().withdrawPlayer(p, cost);
		                    if (r.transactionSuccess()) {
		                        p.sendMessage(ChatColor.BLUE + "You have bought " + amount + " xp for $" + cost);
		                        p.giveExp(amount);
		                    } else p.sendMessage(ChatColor.RED + "You don't have enough money to buy " + amount + " xp for " + cost);
	                	} else {
	                		sender.sendMessage(ChatColor.RED + "Amount has to be greater than zero.");
	                		sender.sendMessage(errorMessage);
	                		sender.sendMessage(errorMessage2);
	                		
	                	}
	                } else sender.sendMessage(ChatColor.RED + "You cannot do that here!");
	            } catch (Exception e) {sender.sendMessage(errorMessage);sender.sendMessage(errorMessage2);}
    		} else {
    			sender.sendMessage(errorMessage);
    			sender.sendMessage(errorMessage2);
    		}
		}
        return true;
    }
}