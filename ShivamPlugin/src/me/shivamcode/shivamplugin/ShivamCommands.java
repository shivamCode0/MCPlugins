package me.shivamcode.shivamplugin;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;

import net.milkbowl.vault.economy.EconomyResponse;

public class ShivamCommands implements CommandExecutor, TabCompleter {

    public String buyAd = "" + ChatColor.RED + ChatColor.BOLD + "OOPS! " + ChatColor.AQUA + "You can't do that without a rank, but don't worry. You can get one with " + ChatColor.YELLOW + ChatColor.BOLD + "/buy";
    public HashMap < UUID, Integer > rtpcd = new HashMap < UUID, Integer > ();
    SettingsManager settings = SettingsManager.getInstance();
    ShivamPlugin plugin;
    public ShivamCommands(ShivamPlugin instance) {
        this.plugin = instance;
        Arrays.asList("ip", "uuid", "buyxp", "shivamrl", "shivamdebug", "tip", "tipall", "getdisplayname", "shivamlogin",
            "shivamlogout", "rtp", "getmat", "shivamtop", "shivamsurvival", "spawn", "setspawn", "shivamhand", "ann", "pvpspawn", "shivamwc",
            "shivampot", "shivamtell", "track", "firework", "auction", "maxbaladd", "tipp", "join", "setjoin", "voteadd").forEach((c) -> {
            plugin.getCommand(c).setExecutor(this);
            plugin.getCommand(c).setTabCompleter(this);
        });
    }

    void enable() {
        Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask(plugin, new Runnable() {
            @Override public void run() {
                try {
                    rtpcd.forEach((key, value) -> {
                        if (rtpcd.isEmpty()) return;
                        int newValue = value - 1;
                        rtpcd.remove(key);
                        if (newValue > 0) rtpcd.put(key, newValue);
                    });
                } catch (Exception e) {}
            }
        }, 20, 20);
    }
    int absolute(int i) {
        return i > 0 ? i : -i;
    }
    public void rtp(Player p, int tries, int maxTries, boolean addToCooldown) {
        rtp(p, tries, maxTries, addToCooldown, addToCooldown);
    }
    public void rtp(Player p, int tries, int maxTries, boolean addToCooldown, boolean checkCooldown) {
        if (checkCooldown && rtpcd.containsKey(p.getUniqueId())) {
            p.sendMessage(ChatColor.AQUA + "[RandomTP] " + ChatColor.RED + "You have to wait " + rtpcd.get(p.getUniqueId()) + " seconds before you can use /rtp again.");
            return;
        } else if (addToCooldown) {
            int cooldown = settings.getConfig().getInt("rtpworlds." + p.getWorld().getName() + ".cooldown", 30);
            rtpcd.put(p.getUniqueId(), cooldown);
        }
        if (tries >= maxTries) {
            p.sendMessage(ChatColor.RED + "Internal error: Too many tries");
            if (addToCooldown) rtpcd.remove(p.getUniqueId());
            return;
        } else {
            World w = p.getWorld();
            if (settings.getConfig().contains("rtpworlds." + w.getName() + ".enabled") && settings.getConfig().getBoolean("rtpworlds." + w.getName() + ".enabled")) {
                int maxX = settings.getConfig().getInt("rtpworlds." + w.getName() + ".maxx", 800);
                int minX = settings.getConfig().getInt("rtpworlds." + w.getName() + ".minx", -maxX);
                int maxZ = settings.getConfig().getInt("rtpworlds." + w.getName() + ".maxz", maxX);
                int minZ = settings.getConfig().getInt("rtpworlds." + w.getName() + ".minz", -maxZ);
                int maxT = settings.getConfig().getInt("rtpworlds." + w.getName() + ".maxtries", 50);
                Random r = new Random();
                int x = r.nextInt(absolute(minX) + maxX) + minX;
                int z = r.nextInt(absolute(minZ) + maxZ) + minZ;
                int y = w.getHighestBlockYAt(x, z) + 1;
                boolean safe = true;
                Material[] unsafeMaterials = {
                    Material.LAVA,
                    Material.STATIONARY_LAVA,
                    Material.WATER,
                    Material.STATIONARY_WATER,
                    Material.AIR,
                    Material.FIRE,
                    Material.CACTUS
                };
                for (Material m: unsafeMaterials)
                    if (w.getBlockAt(x, y - 2, z).getType().equals(m)) safe = false;
                if (safe) {
                    p.setFallDistance(0);
                    p.teleport(new Location(w, x + .5, y + 2, z + .5));
                    p.sendMessage(ChatColor.AQUA + "[RandomTP] You have been randomly teleported to (" + x + ", " + y + ", " + z + ")" + tries);
                    plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                        public void run() {
                            p.setFallDistance(0);
                            p.teleport(new Location(w, x + .5, y, z + .5));
                        }
                    }, 10);
                    plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                        public void run() {
                            p.setFallDistance(0);
                            //p.setHealth(p.getMaxHealth());
                        }
                    }, 20);
                } else rtp(p, tries + 1, maxT, false);
            } else {
                p.sendMessage(ChatColor.RED + "You cannot do that in this world!");
                if (addToCooldown) rtpcd.remove(p.getUniqueId());
            }
        }
    }
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
        if (cmd.getName().equalsIgnoreCase("auction")) { if (sender instanceof Player) Bukkit.dispatchCommand(sender, "npca open");} 
        else if (cmd.getName().equalsIgnoreCase("firework")) {
            if (sender instanceof Player) {
                Player p = (Player) sender;
                if (p.hasPermission("shivamplugin.firework")) {
                    Firework fw = (Firework) p.getWorld().spawnEntity(p.getLocation(), EntityType.FIREWORK);
                    FireworkMeta fwm = fw.getFireworkMeta();
                    fwm.setPower(1);
                    fw.setFireworkMeta(fwm);
                    p.sendMessage("Launched!");
                } else p.sendMessage(buyAd);
            }
        } else if (cmd.getName().equalsIgnoreCase("pvpspawn")) {
            if (sender instanceof Player) {
                Player p = (Player) sender;
                if (settings.getConfig().getStringList("healthworlds.pvp").contains(p.getWorld().getName())) {
                    p.teleport(p.getWorld().getSpawnLocation());
                    p.sendMessage("You teleported to the PVP spawn!");
                } else p.sendMessage(ChatColor.RED + "You cannot do that in this world! ()");
            }
        } else if (cmd.getName().equalsIgnoreCase("track")) {
            if (sender instanceof Player) {
                if (args.length != 0) {
                    Player p = (Player) sender;
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        p.setCompassTarget(t.getLocation());
                        p.sendMessage(ChatColor.GREEN + "Your compass has been set to " + t.getDisplayName() + ChatColor.RESET + ChatColor.GREEN + "'s position. Use this command again to update the position.");
                    } catch (Exception e) {
                        p.sendMessage(ChatColor.RED + "An error occured. Make sure your target is a player and is in the same world as you.");
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /track <player>");
            }
        } else if (cmd.getName().equalsIgnoreCase("tip")) Tip.tip((Player) sender);
        else if (cmd.getName().equalsIgnoreCase("buyxp")) {
            Player p = (Player) sender;
            String errorMessage = ChatColor.RED + "Buy xp for $" + settings.getConfig().getDouble("xpworlds." + p.getWorld().getName(), 0) + " each";
            String errorMessage2 = ChatColor.RED + "Usage: /buyxp <amount>";
            if (args.length == 1) {
                try {
                    if (settings.getConfig().contains("xpworlds." + p.getWorld().getName())) {
                        int amount = Integer.parseInt(args[0]);
                        if (amount > 0) {
                            double cost = settings.getConfig().getDouble("xpworlds." + p.getWorld().getName(), 0) * amount;
                            EconomyResponse r = ShivamPlugin.getEconomy().withdrawPlayer(p, cost);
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
                } catch (Exception e) {
                    sender.sendMessage(errorMessage);
                    sender.sendMessage(errorMessage2);
                }
            } else {
                sender.sendMessage(errorMessage);
                sender.sendMessage(errorMessage2);
            }
        } else if (cmd.getName().equalsIgnoreCase("spawn")) {
            if (args.length == 0 || (!sender.isOp())) {
                if (sender instanceof Player) {
                    Location l = new Location(Bukkit.getWorld(settings.getData().getString("spawn.w")), settings.getData().getDouble("spawn.x"), settings.getData().getDouble("spawn.y"), settings.getData().getDouble("spawn.z"));
                    Player p = (Player) sender;
                    p.teleport(l);
                    p.sendMessage(ChatColor.AQUA + "You teleported to the spawn!");
                }
            } else if (args.length == 1) {
                try {
                    Location l = new Location(Bukkit.getWorld(settings.getData().getString("spawn.w")), settings.getData().getDouble("spawn.x"), settings.getData().getDouble("spawn.y"), settings.getData().getDouble("spawn.z"));
                    Player t = Bukkit.getServer().getPlayer(args[0]);
                    t.teleport(l);
                    t.sendMessage(ChatColor.AQUA + "You teleported to the spawn!");
                    sender.sendMessage(ChatColor.AQUA + t.getDisplayName() + " teleported to the spawn!");
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + "The player is not found!");
                }
            }
        } else if (cmd.getName().equalsIgnoreCase("join")) {
            if (args.length == 1) {
                if (sender instanceof Player) {
                    if (settings.getServers().contains(args[0] + ".w")) {
                    	Location l;
                    	l = new Location(Bukkit.getWorld(settings.getServers().getString(args[0] + ".w")), settings.getServers().getDouble(args[0] + ".x"), settings.getServers().getDouble(args[0] + ".y"), settings.getServers().getDouble(args[0] + ".z"));
                    	Player p = (Player) sender;
                    	p.teleport(l);
                    	p.sendMessage(ChatColor.AQUA + "You teleported!");
                    } else sender.sendMessage("That isn't valid!");
                }
            } else sender.sendMessage("/join <server>");
        } else if (cmd.getName().equalsIgnoreCase("rtp")) {
            if (args.length == 0) {
                if (sender instanceof Player) {
                    Player p = (Player) sender;
                    rtp(p, 0, 10, true, !sender.isOp());
                } else sender.sendMessage(ChatColor.RED + "Only players can teleport themselves! Usage: /rtp [player]");
            }
            if (args.length == 1) {
                if (sender.isOp()) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        rtp(t, 0, 10, true, false);
                        sender.sendMessage(ChatColor.AQUA + "[RandomTP] you randomly teleported " + t.getDisplayName());
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Could not find player '" + args[0] + "'");
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /rtp");
            }
        } else if (sender.isOp()) {
            if (cmd.getName().equalsIgnoreCase("tipp")) {
                if (args.length == 2) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        int i = Integer.parseInt(args[1]);
                        Tip.tip(t, i);
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Could not find player '" + args[0] + "' or index is too high or low");
                    }
                }
                if (args.length == 3) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        int i = Integer.parseInt(args[1]);
                        if (i == -1) {
                            StringBuilder str = new StringBuilder();
                            for (int i2 = 2; i2 < args.length; i2++) str.append(args[i2] + " ");
                            Tip.tip(t, str.toString());
                        } else sender.sendMessage(ChatColor.RED + "Usage: /tipp <player> -1 <message> OR /tipp <player> <index>");
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Could not find player '" + args[0] + "'");
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /tipp <player> <index>");
            } else if (cmd.getName().equalsIgnoreCase("maxbaladd")) {
                if (args.length == 1) {

                } else sender.sendMessage(ChatColor.RED + "HAHA");
            }
            if (cmd.getName().equals("setspawn")) {
                if (sender instanceof Player) {
                    Player p = (Player) sender;
                    settings.getData().set("spawn.x", p.getLocation().getX());
                    settings.getData().set("spawn.y", p.getLocation().getY());
                    settings.getData().set("spawn.z", p.getLocation().getZ());
                    settings.getData().set("spawn.w", p.getWorld().getName());
                    p.sendMessage(ChatColor.GREEN + "You set the spawn!");
                } else sender.sendMessage("Only players can do that!");
            }
            if (cmd.getName().equals("setjoin")) {
                if (sender instanceof Player && args.length == 1) {
                    Player p = (Player) sender;
                    settings.getServers().set(args[0] + ".x", p.getLocation().getX());
                    settings.getServers().set(args[0] + ".y", p.getLocation().getY());
                    settings.getServers().set(args[0] + ".z", p.getLocation().getZ());
                    settings.getServers().set(args[0] + ".w", p.getWorld().getName());
                    settings.saveServers();
                    p.sendMessage(ChatColor.GREEN + "You set the join !");
                } else sender.sendMessage("Only players can do that or wrong usage!");
            }
            if (cmd.getName().equals("shivamwc")) {
                if (sender instanceof Player) {
                    Player p = (Player) sender;
                    p.getWorld().setWeatherDuration(0);
                } else sender.sendMessage("Only players can do that!");
            }
            if (cmd.getName().equals("announce")) {
                if (args.length == 0) sender.sendMessage("Please specify a message!");
                else {
                    StringBuilder str = new StringBuilder();
                    for (int i = 0; i < args.length; i++) str.append(args[i] + " ");
                    Bukkit.getServer().broadcastMessage(ChatColor.translateAlternateColorCodes('&', str.toString()));
                }
            }
            if (cmd.getName().equals("shivamtell")) {
                if (args.length < 2) sender.sendMessage("Please specify a message!");
                else {
                    try {
                        Player p = Bukkit.getPlayer(args[0]);
                        StringBuilder str = new StringBuilder();
                        for (int i = 1; i < args.length; i++) str.append(args[i] + " ");
                        p.sendMessage(ChatColor.translateAlternateColorCodes('&', str.toString()));
                    } catch (Exception e) { sender.sendMessage("Player is invalid"); }
                }
            }
            if (cmd.getName().equals("shivamhand")) {
                if (sender instanceof Player) {
                    Player p = (Player) sender;
                    p.setItemInHand(new ItemStack(Material.DIRT, -128));
                } else sender.sendMessage("Only players can do that!");
            }
            if (cmd.getName().equals("shivamlogin")) {
                if (args.length == 0) {
                    if (sender instanceof Player) {
                        Player p = (Player) sender;
                        plugin.login(p);
                    } else sender.sendMessage("Only players can login themselves! Usage: /shivamlogin [player]");
                } else if (args.length == 1) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        plugin.login(t);
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Could not find player '" + args[0] + "'");
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /shivamlogin [player]");
            }
            if (cmd.getName().equals("shivamlogout")) {
                if (args.length == 0) {
                    if (sender instanceof Player) {
                        Player p = (Player) sender;
                        plugin.logout(p);
                    } else sender.sendMessage("Only players can logout themselves! Usage: /shivamlogout [player]");
                } else if (args.length == 1) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        plugin.logout(t);
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Could not find player '" + args[0] + "'");
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /shivamlogout [player]");
            }
            if (cmd.getName().equals("tipall")) {
                if (args.length != 1) Tip.tipAll();
                else {
                    try {
                        int i = Integer.parseInt(args[0]);
                        for (Player t: Bukkit.getOnlinePlayers()) Tip.tip(t, i);
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + args[0] + " isn't a number or it isn't in the range!");
                    }
                }
            }
            if (cmd.getName().equals("getdisplayname")) {
                if (args.length == 1) {
                    try {
                        Player t = Bukkit.getPlayer(args[0]);
                        sender.sendMessage("DisplayName of " + t.getName() + " is " + t.getDisplayName());
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Error: " + e.toString());
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /getdisplayname <player>");
            }

            if (cmd.getName().equalsIgnoreCase("shivamdebug")) plugin.debug = !plugin.debug;
            if (cmd.getName().equalsIgnoreCase("uuid")) {
                if (args.length == 1) {
                    try {
                        Player t = Bukkit.getServer().getPlayer(args[0]);
                        String uuid = t.getUniqueId().toString();
                        sender.sendMessage(ChatColor.GREEN + "UUID of " + t + " is " + uuid);
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "Cannot find player '" + args[0] + "'");
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /uuid <player>");
            }
            if (cmd.getName().equalsIgnoreCase("shivamrl")) {
                settings.reloadConfig();
                settings.reloadData();
                settings.reloadBlockedWords();
                settings.reloadServers();
                settings.reloadVotes();
                sender.sendMessage(ChatColor.GREEN + "ShivamPlugin configs reloaded!");
            }
            if (cmd.getName().equalsIgnoreCase("getmat")) {
                Player p = (Player) sender;
                p.sendMessage("" + p.getWorld().getBlockAt(p.getLocation()).getType());
            }
            if (cmd.getName().equalsIgnoreCase("shivamtop")) {
                Player p = (Player) sender;
                Location l = p.getLocation();
                l.setY(p.getWorld().getHighestBlockYAt(l));
                p.sendMessage("" + p.getWorld().getBlockAt(l).getType());
                p.teleport(l);
            }
            if (cmd.getName().equalsIgnoreCase("ip")) {
                if (args.length == 1) {
                    try {
                        Player t = Bukkit.getServer().getPlayer(args[0]);
                        String ip = t.getAddress().getHostString();
                        sender.sendMessage(ChatColor.GREEN + "IP of " + t + " is " + ip);
                    } catch (Exception e) {
                        try {
                            String ip = settings.getData().getString("players." + args[0] + ".ip");
                            sender.sendMessage(ChatColor.GREEN + "IP of " + args[0] + " is " + ip);
                        } catch (Exception e1) {
                            sender.sendMessage(ChatColor.RED + "Cannot find player '" + args[0] + "'");
                        }
                    }
                } else sender.sendMessage(ChatColor.RED + "Usage: /ip <player>");
            }
            if (cmd.getName().equalsIgnoreCase("voteadd")) {
                if (args.length == 2) {
                    try {
                        Player t = Bukkit.getServer().getPlayer(args[0]);
                        int amount = Integer.parseInt(args[1]);
                        ShivamVote.vote(t, amount);
                        sender.sendMessage("done!!!");
                    } catch (Exception e) {
                        sender.sendMessage(ChatColor.RED + "some error");
                    }
                    
                } else sender.sendMessage(ChatColor.RED + "Usage: /voteadd <player> <amount>");
            }
        } else sender.sendMessage(ChatColor.RED + "You are not opped.");
        return true;
    }
    @Override
    public List < String > onTabComplete(CommandSender sender, Command cmd, String commandLabel, String[] args) {
        // TODO Auto-generated method stub
        return null;
    }
}