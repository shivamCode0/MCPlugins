package me.shivamcode.shivamplugin;

import java.lang.reflect.Field;
import java.util.Arrays;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.henrya.pingapi.PingAPI;
import org.henrya.pingapi.PingEvent;
import org.henrya.pingapi.PingListener;
import org.henrya.pingapi.PingReply;
import de.myzelyam.api.vanish.VanishAPI;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.craftbukkit.v1_8_R1.entity.CraftPlayer;
import net.minecraft.server.v1_8_R1.ChatComponentText;
import net.minecraft.server.v1_8_R1.ChatSerializer;
import net.minecraft.server.v1_8_R1.EntityPlayer;
import net.minecraft.server.v1_8_R1.MinecraftServer;
import net.minecraft.server.v1_8_R1.PacketPlayOutChat;
import net.minecraft.server.v1_8_R1.PacketPlayOutPlayerListHeaderFooter;

public class ShivamPlugin extends JavaPlugin implements Listener {
	
	PacketPlayOutChat vanishedPacket;
	
	Scoreboard pvpBoard;
	Objective pvpObj;
	Objective healtho;
	
	Scoreboard notPvpBoard;
	Objective notPvpHealthObj;
	Objective healtho1;
	
	String shivam = ChatColor.translateAlternateColorCodes('&', "&c[SHIVAM] ");
	String pro = ChatColor.translateAlternateColorCodes('&', "&9[PRO] ");
	String vip = ChatColor.translateAlternateColorCodes('&', "&a[VIP] ");
	String prefix = ChatColor.translateAlternateColorCodes('&', "&7");
	String heart;
	
	public boolean useProtocolLib;
	public boolean useSuperVanish;

	public ShivamCommands sc;
	public ShivamEvents se;
	public ShivamRecipies sr;
	public ShivamScoreboard ss;
	public ShivamGrapple g;
	
	SettingsManager settings = SettingsManager.getInstance();
	boolean debug = false;
    private static Economy econ = null;
    public static Economy getEconomy() { return econ;  }
    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;
        RegisteredServiceProvider <Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        econ = rsp.getProvider();
        return econ != null;
    }
    private boolean titleChanged = false;
	@Override
    public void onEnable() {
		settings.setup(this);
    	useProtocolLib = Bukkit.getPluginManager().isPluginEnabled("ProtocolLib");
    	useProtocolLib = false;
    	useSuperVanish = Bukkit.getPluginManager().isPluginEnabled("SuperVanish");
    	vanishedPacket = new PacketPlayOutChat(ChatSerializer.a("{\"text\":\"You have vanished!\",\"color\":\"green\"}"), (byte) 2);
    	PingAPI.registerListener(new PingListener() {
            public void onPing(PingEvent event) {
            	PingReply reply = event.getReply();
            	int online = Bukkit.getOnlinePlayers().size();
            	if (useSuperVanish) online -= VanishAPI.getInvisiblePlayers().size();
            	reply.setOnlinePlayers(online);
            	reply.setProtocolVersion(-1);
            	reply.setProtocolName("§bCrafters Online: §f" + online + "    §a✔");
            	reply.setMOTD("§r                   §bShivam§r§6§lMC§a [1.8 - 1.15]\n           §9PvP and survival - Types of fun");
                reply.setPlayerSample(Arrays.asList(ChatColor.DARK_AQUA + "Shivam's Server", ChatColor.AQUA + "Survival", ChatColor.GOLD + "Duels", ChatColor.DARK_GREEN + "Zombie"));
            }
        });
    	
    	int tipDelay = 7200;
    	for (int i = 0; i < Tip.getTips().size(); i++) {
    		final int mi = i;
    		getServer().getScheduler().scheduleSyncRepeatingTask(this, new Runnable() { @Override public void run() { Tip.tipAll(Tip.getTips().get(mi)); } }, i * tipDelay / Tip.getTips().size(), tipDelay);
		}
        if (!setupEconomy()) {
            Bukkit.getServer().getLogger().severe(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        se = new ShivamEvents(this);
        g = new ShivamGrapple(this);
        Bukkit.getServer().getPluginManager().registerEvents(this, this);
        Bukkit.getServer().getPluginManager().registerEvents(se, this);
        Bukkit.getServer().getPluginManager().registerEvents(g, this);
        sc = new ShivamCommands(this);
        sr = new ShivamRecipies(this);
        ss = new ShivamScoreboard(this);
        sc.enable();
        int delay = 600;
        if (settings.getConfig().contains("announcementdelay")) delay = settings.getConfig().getInt("announcementdelay", 60 * 5);
        getServer().getScheduler().scheduleSyncRepeatingTask(this, new Runnable() { @Override public void run() {Tip.tipAll();}  }, delay, delay); 
        
        getServer().getScheduler().scheduleSyncRepeatingTask(this, new Runnable() { @Override public void run() {
        	settings.saveData();
        	for (Player p : Bukkit.getOnlinePlayers()) {	
        		if (useSuperVanish && VanishAPI.isInvisible(p)) ((CraftPlayer) p).getHandle().playerConnection.sendPacket(vanishedPacket);
        		p.setPlayerListName(p.getDisplayName());
        		if (settings.getConfig().contains("alwayssprint." + p.getWorld().getName())) if (p.getFoodLevel() < 10) p.setFoodLevel(10);
        	}
        	}}, 20, 20);
        new BukkitRunnable() {
        	@Override
        	public void run() {
        		if (Bukkit.getServer().getOnlinePlayers().size() > 0) {
        			try {
        				
		                ChatColor hc1 = titleChanged ? ChatColor.GREEN : ChatColor.AQUA;
		                ChatColor hc2 = !titleChanged ? ChatColor.GREEN : ChatColor.AQUA;
	                    String h = hc1 + "Welcome to Shivam's Server!";  
	                    int invsize = 0;
	                    if (useSuperVanish) invsize = VanishAPI.getInvisiblePlayers().size();
	                    String f = hc1 + "Players Online: " + (Bukkit.getServer().getOnlinePlayers().size() - invsize)
	                    		+ "\n" + hc2 + "Total Players: " + Bukkit.getOfflinePlayers().length
	                    		+ "\n" + hc1 + "Server TPS: " + (Math.round(MinecraftServer.getServer().recentTps[0] * 100) / 100.0)
	                    		+ "\n" + ChatColor.RED + ChatColor.BOLD + "Help: /tip, /menu!\n"
	                    		+ ChatColor.GOLD + "Your Ping: <ping>\n"
	                    		+ ChatColor.GOLD + "Your Balance: <bal>\n"
	                    		+ ChatColor.DARK_GREEN +  "Vote credits until\nnext vote level: <votesuntil>";
	                    titleChanged = !titleChanged;
	        			for (Player p : Bukkit.getServer().getOnlinePlayers()) {
	        				PacketPlayOutPlayerListHeaderFooter pa = new PacketPlayOutPlayerListHeaderFooter();
	        				Field a = pa.getClass().getDeclaredField("a");	
	        		        a.setAccessible(true);
	        		        Field b = pa.getClass().getDeclaredField("b");
	        		        b.setAccessible(true);
	        				EntityPlayer ep = ((CraftPlayer) p).getHandle();
	        				String footer = f;
	        				String header = h;
	        				int ping = ep.ping;
	        				String bal = "$" + getEconomy().getBalance(p);
	        				footer = footer.replaceAll("<ping>", "" + ping);
	        				footer = footer.replace("<bal>", bal);
	        				footer = footer.replace("<votesuntil>", "" + ShivamVote.getVoteCreditsToNextLevel(p));
	        				a.set(pa, new ChatComponentText(header));
	        				b.set(pa, new ChatComponentText(footer));
	        				ep.playerConnection.sendPacket(pa);
	        				
	        				PacketPlayOutChat votespacket = new PacketPlayOutChat(ChatSerializer.a("{\"text\":\"Votes until [" + (ShivamVote.getNextVoteRank(p) + ChatColor.RESET  + "]: " + ShivamVote.getVoteCreditsToNextLevel(p)) + "\"}"), (byte) 2);
	        				ep.playerConnection.sendPacket(votespacket);
	        			}
        			} catch(Exception e) {e.printStackTrace();}
        		}
            }
        }.runTaskTimer(this, 0, 10);
    }
    public void onDisable() {
        Bukkit.getServer().getLogger().info(String.format("[%s] Disabled Version %s", getDescription().getName(), getDescription().getVersion()));
    }
    public void login(Player p) {
    	Bukkit.broadcastMessage(p.getDisplayName() + ChatColor.YELLOW + " joined the server.");
    	int times = 5;
            for (Player p1: Bukkit.getOnlinePlayers())
                for (int i = 0; i < times; i++) {
                    getServer().getScheduler().scheduleSyncDelayedTask(this, new Runnable() {
                        public void run() {
                            p1.playSound(p1.getLocation(), Sound.NOTE_BASS_DRUM, 1, 1);
                        }
                    }, i * 4);
                }
    }
    public void logout(Player p) {
    	Bukkit.broadcastMessage(p.getDisplayName() + ChatColor.YELLOW + " left the server.");
    }
}