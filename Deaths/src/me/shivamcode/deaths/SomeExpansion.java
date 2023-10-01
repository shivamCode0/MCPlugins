package me.shivamcode.deaths;

import org.bukkit.OfflinePlayer;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class SomeExpansion extends PlaceholderExpansion {

	private final Main plugin;

	public SomeExpansion(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public String getAuthor() {
		return "shivamCode";
	}

	@Override
	public String getIdentifier() {
		return "deaths";
	}

	@Override
	public String getVersion() {
		return "1.0.0";
	}

	@Override
	public boolean persist() {
		return true; // This is required or else PlaceholderAPI will unregister the Expansion on
						// reload
	}

	@Override
	public String onRequest(OfflinePlayer player, String params) {
		if (params.equalsIgnoreCase("total")) return "" + DeathsAPI.getDeaths(player);
		else for (var a : DamageCause.values())
			if (params.equals(a.toString().toLowerCase().replace("_", ""))) return "" + DeathsAPI.getDeaths(player, a);

		return null;
	}
}