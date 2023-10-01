package me.shivamcode.deaths;

import org.bukkit.OfflinePlayer;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

public class DeathsAPI {

	/**
	 * Get total deaths
	 * 
	 * @param player Player to get num. deaths for
	 * @return death count
	 */
	public static int getDeaths(OfflinePlayer player) {
		return Util.getInstance().getPlayerMap(player).values().stream().reduce(0, Integer::sum);
	}

	/**
	 * Get deaths from a certain cause
	 * 
	 * @param p     Player to get num. deaths for
	 * @param cause Cause to filter by
	 * @return death count
	 */
	public static int getDeaths(OfflinePlayer p, DamageCause cause) {
		var a = Util.getInstance().getPlayerMap(p).get(cause.toString().toLowerCase());
		if (a == null) return 0;
		return a;
	}

}
