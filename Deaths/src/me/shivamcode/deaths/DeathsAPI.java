package me.shivamcode.deaths;

import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

public class DeathsAPI {

	/**
	 * Get total deaths
	 * 
	 * @param p Player to get num. deaths for
	 * @return death count
	 */
	public static int getDeaths(Player p) {
		return Util.getInstance().getPlayerMap(p).values().stream().reduce(0, Integer::sum);
	}

	/**
	 * Get deaths from a certain cause
	 * 
	 * @param p     Player to get num. deaths for
	 * @param cause Cause to filter by
	 * @return death count
	 */
	public static int getDeaths(Player p, DamageCause cause) {
		return Util.getInstance().getPlayerMap(p).get(cause.toString().toLowerCase());
	}

}
