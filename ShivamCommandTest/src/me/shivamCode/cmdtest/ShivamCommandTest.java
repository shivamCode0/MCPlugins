package me.shivamCode.cmdtest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ShivamCommandTest extends JavaPlugin implements Listener {

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void on(PlayerCommandPreprocessEvent e) {
		Player p = e.getPlayer();

		if (!e.getPlayer().isOp())
			return;

		// The entire string (ex. "/test 123 abc ") without fixing
		String message = e.getMessage();
//		p.sendMessage(message);

		String[] stringArray = message.trim().split("\\s+");
		String cmd = stringArray[0].substring(1);
		String[] args = Arrays.copyOfRange(stringArray, 1, stringArray.length);

//		p.sendMessage("Args: '" + String.join(", ", args) + "'");
//		p.sendMessage("Command: '" + cmd + "'");

		if (cmd.equalsIgnoreCase("testcmd")) {
			e.setCancelled(true);

			String cmd1 = args[0];
			String[] args1 = Arrays.copyOfRange(args, 1, args.length);

			Bukkit.getLogger().info("---------");
			for (String a : args1)
				Bukkit.getLogger().info(a);
			Bukkit.getLogger().info("---------");

			List<Object> argsFormatted = new ArrayList<Object>();

			for (String a : args1) {
				try {
					double d = Double.parseDouble(a);

					if ((d == Math.floor(d)) && !Double.isInfinite(d) && !a.contains("."))
						argsFormatted.add((int) d);
					else
						argsFormatted.add((double) d);
				} catch (NumberFormatException err) {
					argsFormatted.add(a);
				}
			}

//			List<Class<?>> argTypes = Util.map(Arrays.asList(args), Object::getClass);

			Class<?>[] argTypes = Util.getTypes(argsFormatted);

			try {
				Method m = p.getClass().getMethod(cmd1, (Class<?>[]) argTypes);
				p.sendMessage(Util.methodToStringNicely(m));
				p.sendMessage(
						ChatColor.GREEN + "Running method " + cmd1 + "(" + Util.representList(argsFormatted) + ")");
				try {
					m.invoke(p, argsFormatted.toArray());
				} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e1) {
					// TODO Auto-generated catch block
					p.sendMessage(ChatColor.RED + "Error: " + e1.getMessage());
					e1.printStackTrace();
				}
			} catch (NoSuchMethodException e1) {
				// TODO Auto-generated catch block
				p.sendMessage(ChatColor.RED + "Method signature " + cmd1 + "("
						+ Util.join(Util.typesToStrings(argTypes), ", ")
						+ ") does not exist. Some valid ones are below.");
				Util.printMethodUsage(p, args[0]);
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

		} else if (cmd.equalsIgnoreCase("testcmdhelp")) {
			e.setCancelled(true);

			if (args.length != 1) {
				p.sendMessage("Usage: /testcmdhelp <method or *>");
			}

			Util.printMethodUsage(p, args[0], true);
		}

	}

}
