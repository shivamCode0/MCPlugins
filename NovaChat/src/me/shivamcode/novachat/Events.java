package me.shivamcode.novachat;

import org.bukkit.event.Listener;

public class Events implements Listener {

	private Settings.Config config;
	private Settings.Config data;
	private Main pl;

	public Events(Main pl) {
		this.pl = pl;
		this.config = Settings.getConfig("config");
		this.data = Settings.getConfig("data");
	}
}
