package me.shivamCode.plugin;

import java.util.Arrays;
import java.util.Collection;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.ListenerOptions;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.comphenix.protocol.wrappers.WrappedServerPing;

import de.myzelyam.api.vanish.VanishAPI;

public class Main extends JavaPlugin implements Listener {

	BossBar b;
	@SuppressWarnings("deprecation")
	public void onEnable() {
		Bukkit.getPluginManager().registerEvents(this, this);
		ProtocolLibrary.getProtocolManager().addPacketListener(new PacketAdapter(this, ListenerPriority.NORMAL, Arrays.asList(PacketType.Status.Server.OUT_SERVER_INFO), ListenerOptions.ASYNC) {
	        @Override
	        public void onPacketSending(PacketEvent event) {
	            WrappedServerPing ping = event.getPacket().getServerPings().read(0);
	            int playersAmountToShow = Bukkit.getOnlinePlayers().size() - VanishAPI.getInvisiblePlayers().size();
	            ping.setVersionProtocol(-1);
	    		ping.setVersionName("§f" + playersAmountToShow + " player" + (playersAmountToShow == 1 ? "" : "s") + " online         §a✓");
	    		ping.setPlayers((Iterable<? extends WrappedGameProfile>)null);
	        }
	    });Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override public void run() {
				Collection<? extends Player> onlinePlayers = Bukkit.getOnlinePlayers();
				if (onlinePlayers.size() == 0) return;
				try { b.removeAll(); } catch (Exception e) {}
				b = Bukkit.createBossBar("§bYou are playing on §cmc.shivam.pro", BarColor.BLUE, BarStyle.SEGMENTED_20, new BarFlag[0]);
				for (Player p : onlinePlayers) {
					p.setPlayerListName(p.getDisplayName());
					p.setPlayerListHeader("§bYou are playing on §cmc.shivam.pro");
					p.setPlayerListFooter("§r\n§a>§b >§6 >§9 1.16 Survival Server§6 < §b<§a <§r\n§c-=-=-=-§2 mc.shivam.pro§c -=-=-=-\n§r\n§bPlayers Online: "
							+ (Bukkit.getOnlinePlayers().size() - VanishAPI.getInvisiblePlayers().size()));
					b.addPlayer(p);
				}
			}
		}, 20, 20);
	}
	public void onDisable() {
		try { b.removeAll(); } catch (Exception e) { Bukkit.getLogger().warning(e.getMessage()); }
	}
	@EventHandler(priority = EventPriority.HIGH)
	public void on(PlayerDeathEvent e) {
		Player p = e.getEntity();
		String deathMessage = e.getDeathMessage();
		deathMessage = deathMessage.replace(p.getName(), p.getDisplayName());
		if (p.getKiller() != null) deathMessage = deathMessage.replace(p.getKiller().getName(), p.getKiller().getDisplayName());
		e.setDeathMessage(deathMessage);
	}
	@EventHandler public void on(PlayerCommandPreprocessEvent e) {
		Player p = e.getPlayer();
		String cmd1 = e.getMessage().trim().substring(1).split(" ")[0];
		String cmd = cmd1.replace("bukkit:", "");
		
		String s1 = e.getMessage().trim();
		while (s1.contains("  ")) s1 = s1.replaceAll("  ", " ");
		String[] stringArray = s1.split(" ");
		String[] args = Arrays.copyOfRange(stringArray, 1, stringArray.length);
		if (!p.isOp()) {
			if (cmd1.contains(":")) {
				e.setCancelled(true);
//				p.sendMessage("");
			} else {	
				for (String s : Arrays.asList("about", "pl", "plugins", "ver", "version", "bukkit")) {
					if (cmd.equalsIgnoreCase(s)) {
						e.setCancelled(true);
						p.sendMessage("§cYou can't use that command here.");
						break;
					}
				}
				if (cmd.equalsIgnoreCase("op")) {
					if (args.length == 1) p.sendMessage("Opped " + args[1]);
					else p.sendMessage("§cUsage: /op <player>");
					e.setCancelled(true);
				}
			}
			
		}
	}
}
