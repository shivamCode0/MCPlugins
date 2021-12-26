package me.shivamcode.medic;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent.RegainReason;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;

public class Medic extends JavaPlugin implements Listener {
	public static boolean DEBUG_MODE = false;
	String version = "v0.0.0";

	String suffix = ChatColor.DARK_GRAY + " (Medic " + version + ")";

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
		Bukkit.getServer().getLogger().info("---------------------------------------------------");
		Bukkit.getServer().getLogger().info("Medic Loaded!");
		Bukkit.getServer().getLogger().info("Made by shivamCode! Link: https://dev.bukkit.org/projects/medic-1");
		Bukkit.getServer().getLogger().info("---------------------------------------------------");
		getConfig().options().copyDefaults(true);
		saveConfig();
		version = getDescription().getVersion();
		suffix = ChatColor.DARK_GRAY + " (Medic " + version + ")";
	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("medic")) {
			if (!sender.hasPermission("medic.help"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else {
				Util.sendDividingBar(sender);
				sender.sendMessage(ChatColor.AQUA + "/heal [player]");
				sender.sendMessage(ChatColor.AQUA + "/healthinfo <player>");
				sender.sendMessage(ChatColor.AQUA + "/sethealth <player> <health>");
				sender.sendMessage(ChatColor.AQUA + "/sethunger <player> <hunger>");
				sender.sendMessage(ChatColor.AQUA + "/setsaturation <player> <saturation>");
				sender.sendMessage(ChatColor.AQUA + "/setmaxhealth <player> <maxhealth>");
				sender.sendMessage(ChatColor.DARK_AQUA + "Medic v" + version + " plugin made by shivamCode");
				Util.sendDividingBar(sender);
			}
		} else if (cmd.getName().equalsIgnoreCase("heal")) {
			if (!sender.hasPermission("medic.heal"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else {
				if (args.length > 1)
					sender.sendMessage(ChatColor.RED + "Usage: /heal [player]" + suffix);
				else {

					Player t = null;
					if (args.length == 1)
						t = Bukkit.getServer().getPlayer(args[0]);

					if (t == null)
						try {
							t = (Player) sender;
							try {
								double health = t.getHealth();
								if (health == 0)
									throw new Exception(ChatColor.DARK_RED + t.getDisplayName() + " is dead.");
								double maxHealth = Util.getMaxHealth(t);
								final double amount = maxHealth - health;
								final EntityRegainHealthEvent erhe = new EntityRegainHealthEvent(t, amount,
										RegainReason.CUSTOM);
								getServer().getPluginManager().callEvent(erhe);
								if (erhe.isCancelled())
									return true;

								double newAmount = t.getHealth() + erhe.getAmount();
								if (newAmount > maxHealth)
									newAmount = maxHealth;

								t.setHealth(newAmount);
								t.setFoodLevel(20);
								t.setSaturation(20);
								try {
									t.setArrowsInBody(0);
								} catch (NoSuchMethodError e) {
								}
								t.setFireTicks(0);
								for (final PotionEffect effect : t.getActivePotionEffects())
									t.removePotionEffect(effect.getType());

								sender.sendMessage(ChatColor.GREEN + "Healed " + t.getDisplayName());
							} catch (Exception e) {
								sender.sendMessage(ChatColor.RED + "Usage: " + e.toString() + suffix);
							}
						} catch (Exception e) {
							if (DEBUG_MODE)
								Bukkit.getLogger().warning(e.toString());
							sender.sendMessage(e.toString());
						}
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("healthinfo")) {
			if (!sender.hasPermission("medic.healthinfo"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else {
				if (args.length != 1)
					sender.sendMessage(ChatColor.RED + "Usage: /healthinfo <player>" + suffix);
				else {
					Player t = Bukkit.getServer().getPlayer(args[0]);
					if (t == null)
						sender.sendMessage(ChatColor.RED + "Could not find player!");
					else {
						double maxHealth = Util.getMaxHealth(t);

						Util.sendDividingBar(sender);
						sender.sendMessage(ChatColor.DARK_AQUA + "Health Info for " + t.getDisplayName());
						sender.sendMessage(
								ChatColor.AQUA + "Health: " + Util.formatNumNicely(t.getHealth(), maxHealth));
						sender.sendMessage(ChatColor.AQUA + "Hunger: " + Util.formatNumNicely(t.getFoodLevel()));
						sender.sendMessage(ChatColor.AQUA + "Saturation: " + Util.formatNumNicely(t.getSaturation()));
						sender.sendMessage(ChatColor.AQUA + "Max Health: " + Util.round(maxHealth));
						Util.sendDividingBar(sender);
					}
				}
			}
		} else if (cmd.getName().equalsIgnoreCase("sethealth")) {
			if (!sender.hasPermission("medic.sethealth"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else if (args.length != 2)
				sender.sendMessage(ChatColor.RED + "Usage: /sethealth <player> <health>" + suffix);
			else {
				Player target = Bukkit.getServer().getPlayer(args[0]);
				if (target == null) {
					sender.sendMessage(ChatColor.RED + "Could not find player!");
				} else if (args.length == 2) {
					try {
						target.setHealth(Double.parseDouble(args[1]));
						sender.sendMessage(
								ChatColor.GREEN + "Set " + target.getDisplayName() + "'s health to " + args[1]);
						return true;
					} catch (Exception e) {
						if (DEBUG_MODE)
							Bukkit.getLogger().warning(e.toString());
						sender.sendMessage(ChatColor.RED + target.getDisplayName() + ChatColor.RED + " can only have "
								+ Util.round(Util.getMaxHealth(target))
								+ " health points! Usually a player has 20 health (10 hearts). One heart is 2 health points!");
					}
				}
				sender.sendMessage(ChatColor.RED + "Usage: /sethealth <player> <health>" + suffix);
			}
		} else if (cmd.getName().equalsIgnoreCase("setmaxhealth")) {
			if (!sender.hasPermission("medic.setmaxhealth"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else if (args.length != 2)
				sender.sendMessage(ChatColor.RED + "Usage: /setmaxhealth <player> <health>" + suffix);
			else {
				Player t = Bukkit.getServer().getPlayer(args[0]);
				if (t == null) {
					sender.sendMessage(ChatColor.RED + "Could not find player!");
				} else if ((args.length == 2)) {
					try {
						Util.setMaxHealth(t, Double.parseDouble(args[1]));
						sender.sendMessage(
								ChatColor.GREEN + "Set " + t.getDisplayName() + "'s max health to " + args[1]);
						return true;
					} catch (Exception e) {
						if (DEBUG_MODE)
							Bukkit.getLogger().warning(e.toString());
						sender.sendMessage(ChatColor.RED + "Error: " + ChatColor.RED + e.toString());
					}
				}
				sender.sendMessage(ChatColor.RED + "Usage: /setmaxhealth <player> <health>" + suffix);
			}
		} else if (cmd.getName().equalsIgnoreCase("sethunger")) {
			if (!sender.hasPermission("medic.sethunger"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else if (args.length != 2)
				sender.sendMessage(ChatColor.RED + "Usage: /sethunger <player> <hunger>" + suffix);
			else {
				Player target = Bukkit.getServer().getPlayer(args[0]);
				if (target == null)
					sender.sendMessage(ChatColor.RED + "Could not find player!");
				else if (args.length == 2) {
					try {
						target.setFoodLevel(Integer.parseInt(args[1]));
						sender.sendMessage(
								ChatColor.GREEN + "Set " + target.getDisplayName() + "'s hunger level to " + args[1]);
						return true;
					} catch (Exception e) {
						if (DEBUG_MODE)
							Bukkit.getLogger().warning(e.toString());
						sender.sendMessage(ChatColor.RED + target.getDisplayName() + ChatColor.RED
								+ " cannot have that much hunger! Usually a player has 20 hunger (10 bars) One hunger bar is equal to 2 hunger points!");
					}
				}
				sender.sendMessage(ChatColor.RED + "Usage: /sethunger <player> <hunger>" + suffix);
			}
		} else if (cmd.getName().equalsIgnoreCase("setsaturation")) {
			if (!sender.hasPermission("medic.setsaturation"))
				sender.sendMessage(ChatColor.RED + "You do not have access to that command! Ask an admin to /op "
						+ sender.getName() + " or give you permission!");
			else if (args.length != 2)
				sender.sendMessage(ChatColor.RED + "Usage: /setsaturation <player> <saturation>" + suffix);
			else {
				Player target = Bukkit.getServer().getPlayer(args[0]);

				if (target == null) {
					sender.sendMessage(ChatColor.RED + "Could not find player!");
				} else if (args.length == 2) {
					try {
						target.setSaturation(Integer.parseInt(args[1]));
						sender.sendMessage(ChatColor.GREEN + "Set " + target.getDisplayName()
								+ "'s saturation level to " + args[1]);
						return true;
					} catch (Exception e) {
						e.printStackTrace();
						if (DEBUG_MODE)
							Bukkit.getLogger().warning(e.toString());
						sender.sendMessage(ChatColor.RED + target.getDisplayName() + ChatColor.RED
								+ " cannot have that much saturation! Usually a player has 20 saturation.");
					}
				}

				sender.sendMessage(ChatColor.RED + "Usage: /setsaturation <player> <saturation>" + suffix);
			}
		}
		return true;
	}
}