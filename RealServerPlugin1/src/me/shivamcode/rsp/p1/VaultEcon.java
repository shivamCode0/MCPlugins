package me.shivamcode.rsp.p1;

import java.util.logging.Logger;

import org.bukkit.plugin.RegisteredServiceProvider;

import net.milkbowl.vault.economy.Economy;

public class VaultEcon {

	private static Economy econ;
	private Main main;
	private static final Logger log = Logger.getLogger("Minecraft");

	public VaultEcon(Main main) {
		this.main = main;
		if (!setupEconomy()) {
			log.severe(String.format("[%s] - Disabled due to no Vault dependency found!",
					main.getDescription().getName()));
			main.getServer().getPluginManager().disablePlugin(main);
			return;
		}
	}

	private boolean setupEconomy() {
		if (main.getServer().getPluginManager().getPlugin("Vault") == null) return false;

		RegisteredServiceProvider<Economy> rsp = main.getServer().getServicesManager().getRegistration(Economy.class);
		if (rsp == null) return false;

		econ = rsp.getProvider();
		return econ != null;
	}

	public static Economy getEconomy() {
		return econ;
	}

}
