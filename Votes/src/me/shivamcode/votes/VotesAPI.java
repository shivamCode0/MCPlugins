package me.shivamcode.votes;

import org.bukkit.entity.Player;

public class VotesAPI {

	/**
	 * Get total deaths
	 * 
	 * @param p Player to get num. deaths for
	 * @return death count
	 */
	public static int getVotes(Player p) {
		return Util.getInstance().getPlayerMap(p.getName()).values().stream().reduce(0, Integer::sum);
	}

	/**
	 * Get deaths from a certain cause
	 * 
	 * @param p     Player to get num. deaths for
	 * @param cause Cause to filter by
	 * @return death count
	 */
	public static int getVotes(Player p, String platform) {
		return Util.getInstance().getPlayerMap(p.getName()).get(platform.toLowerCase());
	}

}
