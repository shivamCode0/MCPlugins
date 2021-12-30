package me.shivamCode.chat;

import java.lang.reflect.Method;
import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.entity.Player;

public class Util {

	public Color hex2Rgb(String colorStr) {
		  return new Color(
		          Integer.valueOf( colorStr.substring( 1, 3 ), 16 ),
		          Integer.valueOf( colorStr.substring( 3, 5 ), 16 ),
		          Integer.valueOf( colorStr.substring( 5, 7 ), 16 ) );

	public void rgbToHsv(String s) {
		Color c = Color.TEAL.t
	}
}
