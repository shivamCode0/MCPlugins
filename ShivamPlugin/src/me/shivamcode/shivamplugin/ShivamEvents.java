package me.shivamcode.shivamplugin;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_8_R1.entity.CraftPlayer;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.server.ServerListPingEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.Vector;

import de.myzelyam.api.vanish.VanishAPI;
import net.elseland.xikage.MythicMobs.MythicMobs;
import net.elseland.xikage.MythicMobs.Mobs.MythicMob;
import net.milkbowl.vault.economy.EconomyResponse;
import net.minecraft.server.v1_8_R1.ChatSerializer;
import net.minecraft.server.v1_8_R1.EnumTitleAction;
import net.minecraft.server.v1_8_R1.PacketPlayOutTitle;

public class ShivamEvents implements Listener {
	public Set<String> chatDelayPlayers = new HashSet<String>();
    public HashMap <UUID, Integer> tfcd = new HashMap <UUID, Integer>();
    public static HashSet <String> validLogMaterials = new HashSet <>(Arrays.asList("LOG", "LOG_2", "LEGACY_LOG", "LEGACY_LOG_2", "ACACIA_LOG", "BIRCH_LOG", "DARK_OAK_LOG", "JUNGLE_LOG", "OAK_LOG", "SPRUCE_LOG"));
    public static HashSet <String> validAxeMaterials = new HashSet<>(Arrays.asList("DIAMOND_AXE", "GOLDEN_AXE", "IRON_AXE", "STONE_AXE", "WOODEN_AXE", "GOLD_AXE", "WOOD_AXE"));
    public static HashSet <Material> logMaterials = new HashSet<>();
    public static HashSet <Material> axeMaterials = new HashSet<>();

    SettingsManager settings = SettingsManager.getInstance();
    ShivamPlugin plugin;
    public ShivamEvents(ShivamPlugin instance) { this.plugin = instance; }
    public void initializeHashSets() {
        for (Material material: Material.values()) {
            if (validLogMaterials.contains(material.name())) logMaterials.add(material);
            if (validAxeMaterials.contains(material.name())) axeMaterials.add(material);
        }
        Bukkit.getLogger().info("Timber Log Materials: " + logMaterials.toString());
        Bukkit.getLogger().info("Timber Axe Materials: " + axeMaterials.toString());
    }
    @EventHandler
    public void onPre(AsyncPlayerPreLoginEvent e) {
    }
    @EventHandler
    public void onCraft(CraftItemEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (p.getWorld().getName().equalsIgnoreCase("pvp1")) {
            p.sendMessage(ChatColor.RED + "You cannot craft here!");
            e.setCancelled(true);
        }
        if (p.getWorld().getName().equalsIgnoreCase(settings.getConfig().getString("hardsurvival"))) {
            for (Material m : Arrays.asList(Material.LEATHER_HELMET, Material.LEATHER_CHESTPLATE, Material.LEATHER_LEGGINGS, Material.LEATHER_BOOTS,
            		Material.IRON_HELMET, Material.IRON_CHESTPLATE, Material.IRON_LEGGINGS, Material.IRON_BOOTS, Material.GOLD_HELMET, Material.GOLD_CHESTPLATE,
            		Material.GOLD_LEGGINGS, Material.GOLD_BOOTS, Material.DIAMOND_HELMET, Material.DIAMOND_CHESTPLATE, Material.DIAMOND_LEGGINGS, Material.DIAMOND_BOOTS)) {
            	if (e.getRecipe().getResult().getType().equals(m)) {
            		e.setCancelled(true);
            		p.sendMessage(ChatColor.RED + "This is hardcore. You can't craft armor!");
            		return;
            	}
            }
        }
    }
    @EventHandler
    public void onMobKill(EntityDeathEvent event) {
        try {
            Player p = (Player) event.getEntity().getKiller();
            if (p.getWorld().getName().equalsIgnoreCase("pvp1")) {
                settings.getData().set("pvpkills." + p.getUniqueId().toString(), settings.getData().getInt("pvpkills." + p.getUniqueId().toString(), 0) + 1);
                settings.saveData();
            }
            if (settings.getConfig().contains("moneyworlds." + p.getWorld().getName())) {
                double amount = settings.getConfig().getDouble("moneyworlds." + p.getWorld().getName(), 0);
                EconomyResponse r = ShivamPlugin.getEconomy().depositPlayer(p, amount);
                if (r.transactionSuccess()) p.sendMessage(ChatColor.BLUE + "You have been paid $" + amount + " for killing a " + event.getEntityType().toString().toLowerCase());
            }
        } catch (Exception e) {}
    }
    @EventHandler
    public void onPlayerUse(PlayerInteractEvent e) {
        try {
            Player p = (Player) e.getPlayer();
            if (p.getWorld().getName().equalsIgnoreCase("pvp1")) {
                if (e.getItem().getType() == Material.PAPER) {
                    p.sendMessage("You will be teleported in 3 seconds.");
                    plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                        public void run() {
                            Bukkit.dispatchCommand(p, "pvpspawn");
                        }
                    }, 60);
                }
            }
        } catch (Exception e1) {}
    }
    @EventHandler
    public void onItemDrop(PlayerDropItemEvent e) {
        try {
            Player p = (Player) e.getPlayer();
            if (p.getWorld().getName().equalsIgnoreCase("pvp1")) {
                if (e.getItemDrop().getItemStack().getType() == Material.PAPER) e.setCancelled(true);
            }
        } catch (Exception e1) {}
    }
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent e) {
        Player p = e.getEntity();
        World w = p.getWorld();
        String header = ChatColor.translateAlternateColorCodes('&', settings.getConfig().getString("worldnames." + w.getName(), ""));
        Player killer = p.getKiller();
        if (killer != null) e.setDeathMessage(header + p.getDisplayName() + " died in the midst of fighting " + killer.getDisplayName() + ".");
        else e.setDeathMessage(e.getDeathMessage().replaceAll(p.getName(), header + p.getDisplayName()));
        if (settings.getConfig().getStringList("nodeathworlds").contains(p.getWorld().getName())) {
            p.setHealth(p.getMaxHealth());
            for (PotionEffect effect: p.getActivePotionEffects()) p.removePotionEffect(effect.getType());
            p.sendMessage(ChatColor.RED + "You Died!");
            PacketPlayOutTitle title = new PacketPlayOutTitle(EnumTitleAction.TITLE, ChatSerializer.a("{\"text\":\"You Died\",\"bold\":true,\"color\":\"red\"}"));
            PacketPlayOutTitle subtitle = new PacketPlayOutTitle(EnumTitleAction.SUBTITLE, ChatSerializer.a("{\"text\":\"and lost 38% of your money!\",\"bold\":false,\"color\":\"yellow\"}"));
            PacketPlayOutTitle length = new PacketPlayOutTitle(5, 60, 5);
            ((CraftPlayer) p).getHandle().playerConnection.sendPacket(title);
            ((CraftPlayer) p).getHandle().playerConnection.sendPacket(subtitle);
            ((CraftPlayer) p).getHandle().playerConnection.sendPacket(length);
            p.teleport(p.getWorld().getSpawnLocation());
            p.setVelocity(new Vector());
            p.setFoodLevel(20);
            p.setSaturation(20);
            p.setFireTicks(0);
            double moneyLost = Math.round(ShivamPlugin.getEconomy().getBalance(p) * .38);
            ShivamPlugin.getEconomy().withdrawPlayer(p, moneyLost);
            if (killer != null) {
                ShivamPlugin.getEconomy().depositPlayer(killer, moneyLost);
                killer.sendMessage(header + ChatColor.GREEN + "You killed " + p.getDisplayName() + ChatColor.GREEN + " and took $" + Math.round(moneyLost) + " from them");
                p.sendMessage(header + ChatColor.RED + killer.getDisplayName() + " killed you and took $" + Math.round(moneyLost) + " from you");
            } else p.sendMessage(header + ChatColor.RED + "You died and lost $" + Math.round(moneyLost));
            plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                public void run() {
                    p.setFireTicks(0);
                }
            }, 5);
        } else {
        	Date d = new Date();
        	SimpleDateFormat df = new SimpleDateFormat("MMM yyyy HH:mm:ss");
        	long t = d.getTime();
        	Location l = e.getEntity().getLocation();
        	settings.getData().set("deaths." + p.getName() + "." + t + ".loc", "" + l.getBlockX() + ", " + l.getBlockY() + ", " + l.getBlockZ());
        	settings.getData().set("deaths." + p.getName() + "." + t + ".date", df.format(d));
        	settings.saveData();
        	plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                public void run() {
                	String deathSub = "(" + l.getBlockX() + ", " + l.getBlockY() + ", " + l.getBlockZ() + ").";
                	p.sendMessage(ChatColor.RED + "You died at " + deathSub);
                	 PacketPlayOutTitle title = new PacketPlayOutTitle(EnumTitleAction.TITLE, ChatSerializer.a("{\"text\":\"You died at\",\"bold\":true,\"color\":\"red\"}"));
                     PacketPlayOutTitle subtitle = new PacketPlayOutTitle(EnumTitleAction.SUBTITLE, ChatSerializer.a("{\"text\":\"" + deathSub + "\",\"bold\":false,\"color\":\"red\"}"));
                     PacketPlayOutTitle length = new PacketPlayOutTitle(5, 60, 5);
                     ((CraftPlayer) p).getHandle().playerConnection.sendPacket(title);
                     ((CraftPlayer) p).getHandle().playerConnection.sendPacket(subtitle);
                     ((CraftPlayer) p).getHandle().playerConnection.sendPacket(length);
                }
            }, 100);
        }
    }
    @EventHandler
    public void ServerListPing(ServerListPingEvent e) {
    	e.setMotd(ChatColor.translateAlternateColorCodes('&', "&a&lJoin now using &c[1.8 - 1.16]                                 &r&6&lNEW! &r&6Custom Server Plots!"));
        if (settings.getData().contains("ips." + e.getAddress().getHostAddress().replace('.', '-') + ".name")) {
        
//        + settings.getData().getString("ips." + e.getAddress().getHostAddress().replace('.', '-') + ".name")));
            
            String name = settings.getData().getString("ips." + e.getAddress().getHostAddress().replace('.', '-') + ".name");
            Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + name + " [" + e.getAddress().getHostAddress() + "] pinged the server in the serverlist.");
        } else Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "IP " + e.getAddress().getHostAddress() + " pinged the server in the serverlist.");
    }
    @EventHandler
    public void onBreak(BlockBreakEvent e) {
    	Block b = e.getBlock();
    	for (Material m : Arrays.asList(Material.COMMAND, Material.BEDROCK, Material.ENDER_PORTAL_FRAME, Material.BARRIER))
    	if (b.getType().equals(m) && (!e.getPlayer().isOp())) e.setCancelled(true);
    }
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent e) {
    	Block b = e.getBlock();
    	for (Material m : Arrays.asList(Material.COMMAND, Material.BEDROCK, Material.ENDER_PORTAL_FRAME, Material.BARRIER))
    	if (b.getType().equals(m) && (!e.getPlayer().isOp())) e.setCancelled(true);
    	for (Material m : Arrays.asList(Material.CHEST, Material.TRAPPED_CHEST, Material.ENDER_CHEST, Material.DROPPER, Material.DISPENSER, Material.HOPPER, Material.TNT))
    		if (b.getType().equals(m)) for (Player p : Bukkit.getOnlinePlayers())
    			if (p.isOp()) p.sendMessage(ChatColor.YELLOW + e.getPlayer().getName() + " placed " + m.toString() + " at (" + b.getX() + ", " + b.getY() + ", " + b.getZ() + ", " + b.getWorld().getName() + ")");
        if (!e.getPlayer().isOp() && settings.getConfig().contains("lifeblocks." + e.getBlock().getWorld().getName())) {
            int blockLifespan = settings.getConfig().getInt("lifeblocks." + e.getBlock().getWorld().getName(), 8);
            if (!e.getBlockReplacedState().getType().equals(Material.AIR)) e.setCancelled(true);
            plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                public void run() { e.getBlock().setType(Material.AIR); }
            }, blockLifespan * 20);
        }
    }
    @EventHandler
    public void onSign(SignChangeEvent e) {
    	for (String blockedWord: settings.getBlockedWords().getStringList("blockedwords")) {
    		for (String l : e.getLines())
            if (l.toLowerCase().indexOf(blockedWord.toLowerCase()) != -1) {
            	e.getPlayer().sendMessage(ChatColor.RED + "Your sign change was cancelled because it contained the text '" + blockedWord.toLowerCase() + "'.");
            	e.getPlayer().sendMessage(ChatColor.RED + "Please keep the server a friendly place to be.");
                Bukkit.getLogger().info(ChatColor.RED + e.getPlayer().getName() + "'s sign change was cancelled because it contained the text '" + blockedWord.toLowerCase() + "'.");
                e.setCancelled(true);
            	break;	
            }
        }
    	if (e.getPlayer().isOp()) {
    		String[] list = e.getLines();
    		for (int i = 0; i < list.length; i++) list[i] = ChatColor.translateAlternateColorCodes('&', list[i]);
    	}
    }
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e) {
        Player p = e.getPlayer();
        e.setQuitMessage(null);
        plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            public void run() {
                if ((!plugin.useSuperVanish) || !VanishAPI.isInvisible(p)) plugin.logout(p);
            }
        }, 10);
    }
    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent e) {
    	Player p = e.getPlayer();
    	String vr = ShivamVote.getVoteRank(p);
    	if (vr.length() > 0)
    	e.setFormat(ChatColor.WHITE + "[" + vr + ChatColor.WHITE + "] %s: %s");
    	if (p.getDisplayName().startsWith("" + ChatColor.GRAY)) e.setFormat(ChatColor.WHITE + "[" + vr + ChatColor.WHITE + "] %s" + ChatColor.GRAY + ": " + ChatColor.GRAY + "%s");
    	if (chatDelayPlayers.contains(e.getPlayer().getUniqueId().toString())) {
    		if (p.hasPermission("shivamplugin.chat.vip")) p.sendMessage(ChatColor.RED + "You must wait 1 second between chat messages. You can remove the time by upgrading your rank. Buy or upgrade your rank with /buy");
    		else p.sendMessage(ChatColor.RED + "You must wait 3 seconds between chat messages. You can remove the time by getting a rank. Buy or upgrade your rank with /buy");
    		e.setCancelled(true);
    		return;
    	}
        for (String blockedWord: settings.getBlockedWords().getStringList("blockedwords")) {
            if (e.getMessage().toLowerCase().indexOf(blockedWord.toLowerCase()) != -1) {
            	p.sendMessage(ChatColor.RED + "Your message was cancelled because it contained the text '" + blockedWord.toLowerCase() + "'.");
            	p.sendMessage(ChatColor.RED + "Please keep the server a friendly place to be.");
                Bukkit.getLogger().info(ChatColor.RED + e.getPlayer().getName() + "'s message was cancelled because it contained the text '" + blockedWord.toLowerCase() + "'.");
                e.setCancelled(true);
                break;
            }
        }
        int chatDelay = 3;
        if (p.hasPermission("shivamplugin.chat.vip")) chatDelay = 1;
        if (p.hasPermission("shivamplugin.chat.pro")) chatDelay = 0;
        chatDelayPlayers.add(p.getUniqueId().toString());
        plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            public void run() {
                chatDelayPlayers.remove(p.getUniqueId().toString());
            }
        }, chatDelay * 20 + 2);
    }
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        try {
            Tip.tip(e.getPlayer());
        } catch (Exception e1) {}
        Player p = e.getPlayer();
        if (!p.hasPlayedBefore()) Tip.tip(p);
        settings.getData().set("players." + p.getUniqueId().toString() + ".ip", p.getAddress().getAddress().getHostAddress());
        settings.getData().set("players." + p.getUniqueId().toString() + ".name", p.getName());
        settings.getData().set("ips." + p.getAddress().getAddress().getHostAddress().replace('.', '-') + ".uuid", p.getUniqueId().toString());
        settings.getData().set("ips." + p.getAddress().getAddress().getHostAddress().replace('.', '-') + ".name", p.getName());
        settings.saveData();
        e.setJoinMessage(null);
        plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            public void run() {
                if ((!plugin.useSuperVanish) || !VanishAPI.isInvisible(p))
                    plugin.login(p);
            }
        }, 10);
        int times = 5;
        if ((!plugin.useSuperVanish) || !VanishAPI.isInvisible(p)) {
            for (Player p1: Bukkit.getOnlinePlayers())
                for (int i = 0; i < times; i++) {
                    plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                        public void run() {
                            p1.playSound(p1.getLocation(), Sound.NOTE_BASS_DRUM, 1, 1);
                        }
                    }, i * 4);
                }
        }
    }
    @EventHandler(priority = EventPriority.HIGHEST)
    public void bb(BlockDamageEvent e) {
    	Player p = e.getPlayer();
    	if (settings.getConfig().getStringList("instabreakworlds").contains(p.getWorld().getName())) {
    		if (!Arrays.asList(Material.BEDROCK).contains(e.getBlock().getType())) e.setInstaBreak(true);
    	}
    }
    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent e) {
        Player p = e.getPlayer();
        double maxHealth = settings.getConfig().getDouble("maxhealth." + p.getWorld().getName(), 20);
        plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            public void run() {
                if (p.getWorld().getName().equalsIgnoreCase("pvp1")) {
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " pvpspawn");
                    if (p.getInventory().contains(Material.GOLD_AXE)) {
                        p.getInventory().remove(Material.GOLD_AXE);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " StarterAxe");
                    }
                    if (p.getInventory().contains(Material.WOOD_SWORD)) {
                        p.getInventory().remove(Material.WOOD_SWORD);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " UndeadBlade");
                    }
                    if (p.getInventory().contains(Material.STONE_SWORD)) {
                        p.getInventory().remove(Material.STONE_SWORD);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " SharpUndeadBlade");
                    }
                    if (p.getInventory().contains(Material.BLAZE_ROD)) {
                        p.getInventory().remove(Material.BLAZE_ROD);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " ShiningRod");
                    }
                    if (p.getInventory().contains(Material.IRON_SWORD)) {
                        p.getInventory().remove(Material.IRON_SWORD);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " ShiningSword");
                    }
                    if (p.getInventory().contains(Material.DIAMOND_HOE)) {
                        p.getInventory().remove(Material.DIAMOND_HOE);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " ReaperScythe");
                    }
                    if (p.getInventory().contains(Material.GOLD_SWORD)) {
                        p.getInventory().remove(Material.GOLD_SWORD);
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mm i give " + p.getName() + " 50MMidas");
                    }
                    p.updateInventory();
                }
                p.setMaxHealth(maxHealth);
                p.setHealth(maxHealth);
                if (settings.getConfig().getStringList("flyworlds").contains(p.getWorld().getName())) {
                	p.setAllowFlight(true);
                	p.setFlying(true);
                }
                else if (!p.isOp()) {
                	p.setAllowFlight(false);
                	p.setFlying(false);
                }
            }
        }, 20);
        if (p.getWorld().getName().equalsIgnoreCase("duels")) {
            boolean bool = !settings.getData().getBoolean("duelslist." + p.getUniqueId().toString(), false);
            if (bool) {
                plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                    public void run() {
                        ShivamPlugin.getEconomy().withdrawPlayer(p, ShivamPlugin.getEconomy().getBalance(p) - 100);
                        settings.getData().set("duelslist." + p.getUniqueId().toString(), true);
                        settings.saveData();
                    }
                }, 5);
            }
        }
        if (settings.getConfig().getStringList("healthworlds.pvp").contains(p.getWorld().getName())) {
            boolean bool = !settings.getData().getBoolean("pvplist." + p.getUniqueId().toString(), false);
            if (bool) {
                plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                    public void run() {
                        ShivamPlugin.getEconomy().withdrawPlayer(p, ShivamPlugin.getEconomy().getBalance(p));
                        settings.getData().set("pvplist." + p.getUniqueId().toString(), true);
                        settings.saveData();
                    }
                }, 5);
            }
        }
    }
    @EventHandler
    public void onMobHit(EntityDamageByEntityEvent e) {
        if (e.getDamager().getType() == EntityType.PLAYER) {
            Player p = (Player) e.getDamager();
            try {
                MythicMob mm = MythicMobs.inst().getAPI().getMobAPI().getMythicMobInstance(e.getEntity()).getType();

                // p.sendMessage(mm.getInternalName());
                mm.getDisplayName();
                if (settings.getConfig().contains("healonmobhitworlds." + p.getWorld().getName() + "." + mm.getInternalName())) {
                    double healamount = settings.getConfig().getDouble("healonmobhitworlds." + p.getWorld().getName() + "." + mm.getInternalName(), 0);
                    if (p.getInventory().contains(Material.MAGMA_CREAM)) healamount *= 1.25;
                    else if (p.getInventory().contains(Material.SLIME_BALL)) healamount *= 1.15;
                    try {
                        p.setHealth(p.getHealth() + healamount);
                        //	p.sendMessage(ChatColor.GREEN + "You have been healed " + healamount);
                    } catch (Exception e1) {
                        p.setHealth(p.getMaxHealth());
                    }
                }
            } catch (Exception e1) {}
        }
    }
    @EventHandler
    public void onWeatherChange(WeatherChangeEvent e) { if (settings.getConfig().getStringList("norainworlds").contains(e.getWorld().getName())) e.setCancelled(e.toWeatherState()); }
    @EventHandler public void onPreprocess(PlayerCommandPreprocessEvent e) {
    	String cmd = e.getMessage().substring(1).split(" ")[0];
    	Player p = e.getPlayer();
       // if (event.getPlayer().isOp()) return;
        if ((!p.getWorld().getName().equalsIgnoreCase("duels")) && Arrays.asList("duel", "duels", "1v1", "spec", "ds", "spectate").contains(cmd)) {
        	p.sendMessage(ChatColor.RED + "You can only do that in the duels lobby!");
        	p.sendMessage(ChatColor.RED + "Do /menu and click on duels to go there!");
        	e.setCancelled(true);
        }
        if (cmd.equalsIgnoreCase("op")) {
        	if (!e.getPlayer().isOp()) {
        		p.sendMessage("" + ChatColor.GRAY + ChatColor.ITALIC + "[" + p.getName() + ": Opped " + p.getName() + "]");
        		e.setCancelled(true);
        	}
        }
    }
    @EventHandler
    public void onInventoryClickItem(InventoryClickEvent e) {
//    	int id;
//        if(event.isShiftClick()) id = event.getCurrentItem().getTypeId();
//        else id = event.getCursor().getTypeId();
        for (Material m : Arrays.asList(Material.BOOK_AND_QUILL, Material.WRITTEN_BOOK))
        if (e.getInventory().contains(m)) {
        	e.setCancelled(true);
        	e.getInventory().remove(m);
        	((Player) e.getWhoClicked()).updateInventory();
        }
    }
    
	@SuppressWarnings("deprecation")
	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true) public void explode(EntityExplodeEvent e) {
//		if (e.getLocation().getWorld().getName().equalsIgnoreCase("survival1") && e.getEntity().getType().equals(EntityType.CREEPER)) {
//			return;
//		}
		if (e.isCancelled()) return;
    	float h = 1f;
    	float v = 1.5f;
    	for (Block b : e.blockList()) {
    		Location l = b.getLocation();
    		Material m = b.getType();
    		byte b1 = b.getData();
    		b.setType(Material.AIR);
    		Random r = new Random();
    		float x = (float) (r.nextDouble() - 0.5) * 2 * h;
    		float y = (float) (r.nextDouble() - 0.5) * 2 * v;
    		float z = (float) (r.nextDouble() - 0.5) * 2 * v;
//    		Bukkit.getConsoleSender().sendMessage("x: " + x);
//    		Bukkit.getConsoleSender().sendMessage("y: " + y);
    		FallingBlock fallingBlock = b.getWorld().spawnFallingBlock(l, m, b1);
    		fallingBlock.setDropItem(false);
    		fallingBlock.setVelocity(new Vector(x, y, z));
    	}
    }
}