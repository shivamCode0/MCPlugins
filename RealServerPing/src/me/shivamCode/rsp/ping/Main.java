package me.shivamCode.rsp.ping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.comphenix.protocol.wrappers.WrappedServerPing;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class Main extends JavaPlugin implements Listener {

	private SettingsManager sm;

	List<TextColor> randomColors1 = Arrays.asList("#73FF00", "#FF8248", "#FF42A4", "#BE5DFF", "#54ACFF").stream()
			.map(TextColor::fromCSSHexString).collect(Collectors.toList());
	List<TextColor> randomColors2 = Arrays.asList("#B5D5FF", "#FF7700", "#FFCD2A", "#67B632", "#11DCB6").stream()
			.map(TextColor::fromCSSHexString).collect(Collectors.toList());

	@SuppressWarnings("deprecation")
	public void onEnable() {
		this.sm = SettingsManager.getInstance();
		sm.setup(this, "pinginfo");
		Bukkit.getLogger().info("Enabled rsp ping");
		Bukkit.getServer().getPluginManager().registerEvents(this, this);

		ProtocolManager manager = ProtocolLibrary.getProtocolManager();
		manager.addPacketListener(
				new PacketAdapter(this, ListenerPriority.NORMAL, PacketType.Status.Server.OUT_SERVER_INFO) {
					@Override
					public void onPacketSending(PacketEvent event) {
//						Bukkit.getLogger().info(event.getPacketType().toString());
						if (event.getPacketType().equals(PacketType.Status.Server.OUT_SERVER_INFO)) {

							final WrappedServerPing ping = event.getPacket().getServerPings().read(0);
							// Make sure players have not been hidden when getting the player count
//							boolean playersVisible = ping.isPlayersVisible();

//							String ip = getIP(event.getPlayer());
//							var l_temp = sm.get("pinginfo").getStringList(ip);
//							l_temp = new ArrayList<String>(l_temp);
//							String username = l_temp.size() == 0 ? null : String.join(", ", l_temp);
//							Bukkit.getLogger().info(l_temp.toString());
//							Bukkit.getLogger().info(username);
//							Bukkit.getLogger().info(
//									"Got ping from " + ip + (username == null ? "" : " (likely " + username + ")"));
//							ping.setPlayersMaximum(94);

							String line2 = "§x§f§f§1§a§0§b§lT§x§d§b§2§f§3§0§le§x§b§7§4§5§5§4§lr§x§9§3§5§a§7§9§lr§x§7§0§7§0§9§d§la§x§4§c§8§5§c§2§ll§x§2§8§9§b§e§7§li§x§1§c§a§d§f§3§lt§x§4§0§b§8§d§1§lh §x§6§4§c§4§a§e§lC§x§8§8§d§0§8§c§lu§x§a§b§d§b§6§9§ls§x§c§f§e§7§4§6§lt§x§f§3§f§2§2§4§lo§x§f§c§e§3§2§f§lm"
									+ " §x§f§8§c§6§5§2§lB§x§f§4§a§8§7§4§li§x§f§0§8§b§9§7§lo§x§e§b§6§e§b§a§lm§x§e§7§5§1§d§c§le§x§e§3§3§4§f§f§ls"
									+ " §r§f& §x§f§f§2§a§2§a§lR§x§f§a§5§b§2§0§le§x§f§6§8§c§1§7§lv§x§f§1§b§d§0§d§la§x§e§d§e§f§0§3§lm§x§e§e§f§f§2§7§lp§x§f§3§f§f§6§2§le§x§f§7§f§f§9§d§ld §x§f§c§f§f§d§8§lN§x§f§6§f§9§f§f§le§x§d§c§e§6§f§f§lt§x§c§2§d§3§f§f§lh§x§a§7§c§0§f§f§le§x§8§d§a§d§f§f§lr";

							String advAd = "§r§x§c§3§f§b§f§f§l1§x§b§f§f§6§f§d§l,§x§b§c§f§1§f§a§l0§x§b§8§e§b§f§8§l0§x§b§5§e§6§f§6§l0§x§b§1§e§1§f§4§l+ §x§a§d§d§c§f§1§lN§x§a§a§d§7§e§f§le§x§a§6§d§1§e§d§lw §x§a§3§c§c§e§a§lA§x§9§f§c§7§e§8§ld§x§9§b§c§2§e§6§lv§x§9§8§b§d§e§3§la§x§9§4§b§7§e§1§ln§x§9§1§b§2§d§f§lc§x§8§d§a§d§d§d§le§x§8§9§a§8§d§a§lm§x§8§6§a§3§d§8§le§x§8§2§9§d§d§6§ln§x§7§f§9§8§d§3§lt§x§7§b§9§3§d§1§ls";
							String line1feature = "" + advAd;

							for (int i = 0; i < 4; i++) Math.random(); // fix random

							if (Math.random() > 0.4) {
								line1feature = "§x§0§0§f§b§6§42§x§0§5§f§a§6§f0§x§0§a§f§8§7§a0§x§0§e§f§7§8§5+ §x§1§3§f§5§9§0N§x§1§8§f§4§9§be§x§1§d§f§2§a§6w"
										+ " §x§2§2§f§1§b§1E§x§2§6§f§0§b§bn§x§2§b§e§e§c§6c§x§3§0§e§d§d§1h§x§3§5§e§b§d§ca§x§3§9§e§a§e§7n§x§3§e§e§8§f§2t§x§4§3§e§7§f§ds";
							}
							{
								String a1 = "§b1.19 Update§r §f✢ §c§lShivamGames";
								ping.setVersionName(
										"§e§l§m⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯>§r                                   §r" + a1
												+ " §a✔");
							}

							if (Math.random() > 0.3) {
								String a1 = randomGradient("Custom Skills & Stats", true);
								String a2 = randomGradient("80+ Biomes & Revamped Nether", false);
								line2 = a1 + "§r §f| §r" + a2;
							}

//							if (l_temp.size() == 1) {
//								line1feature = randomGradient("Welcome " + l_temp.get(0), l_temp.get(0).length() < 13);
////								line2 = "§x§f§b§2§e§2§e§lC§x§e§f§4§c§4§e§lu§x§e§3§6§b§6§e§ls§x§d§7§8§9§8§e§lt§x§c§b§a§7§a§d§lo§x§b§f§c§6§c§d§lm §x§b§3§e§4§e§d§lW§x§a§6§f§3§f§5§lo§x§9§9§f§3§e§5§lr§x§8§c§f§3§d§5§ll§x§7§f§f§2§c§6§ld §x§7§2§f§2§b§6§lG§x§6§5§f§2§a§6§le§x§5§8§f§2§9§6§ln"
////										+ "§r | " + advAd;
//								line2 = randomGradient("Custom World Gen", true) + "§r | " + advAd;
//							}

							ping.setMotD(
									"§x§4§8§e§7§e§dm§x§6§a§e§b§f§0c§x§8§c§e§f§f§3.§x§a§e§f§3§f§6s§x§d§0§f§8§f§9h§x§f§2§f§c§f§ci§x§f§d§e§2§e§2v§x§f§e§b§a§b§aa§x§f§e"
											+ "§9§1§9§1m§x§f§e§6§9§6§9g§x§f§f§4§0§4§0a§x§f§e§3§0§2§dm§x§f§b§5§0§4§5e§x§f§7§7§0§5§ds§x§f§4§9§0§7§4.§x§f§0§b§0§8§cg§x§e§d§d§0§a§4a"
											+ "§r§6 ⛏ " + line1feature + "\n" + line2);
//							ping.setVersionName(
//									"§#48e7ed§l§nS§#7eeef2§l§nh§#b5f4f7§l§ni§#ebfbfb§l§nv§#fdd2d2§l§na§#fe9191§l§nm§#ff5050§nG§#fd3632§na§#f86958§nm§#f29d7e§ne§#edd0a4§ns §r§#00ff00✔");

							int playerCount = ping.getPlayersOnline();
							ping.setPlayers(Arrays
									.asList((playerCount == 1 ? "1 player online" : playerCount + " players online"),
											"§aCompatible version")
									.stream().map(v -> new WrappedGameProfile(UUID.randomUUID(), v))
									.collect(Collectors.toList()));
							ping.setPlayersOnline(ping.getPlayersOnline() + 3);
							ping.setPlayersMaximum(50);
//							ping.setVersionName("test");

//							Hex Color #1
//							#48E7ED
//							Hex Color #2
//							#FDFDFD
//							Hex Color #3
//							#FF2525
//							Hex Color #4
//							#EDD0A4

// &#48e7ed&l&nS&#7eeef2&l&nh&#b5f4f7&l&ni&#ebfbfb&l&nv&#fdd2d2&l&na&#fe9191&l&nm&#ff5050&l&nG&#fd3632&l&na&#f86958&l&nm&#f29d7e&l&ne&#edd0a4&l&ns

//							ping.setPlayersOnline(-1);
							ping.setVersionProtocol(-1);

						}
					}
				});

	}

	@EventHandler
	public void on(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		String ip = getIP(p);
		var l = sm.get("pinginfo").getStringList(ip);
		if (l == null) l = Arrays.asList(p.getName());
		else {
			if (l.contains(p.getName())) return;
			l = new ArrayList<String>(l);
			l.add(p.getName());
		}
		sm.get("pinginfo").set(ip, l);
		sm.save("pinginfo");
	}

//	@EventHandler on(PlayerCommandSendEvent e) {
//		Player p = e.getPlayer();
//		if (p.isOp() || p.hasPermission("showallcommands")) return;
//		
//		
//	}

	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("getmenu")) {
		}
		return false;
	}

	public String getIP(Player p) {
		return p.getAddress().getAddress().toString().replace("/", "").replaceAll("\\.", "_");
	}

	public static <T> T getRandomElement(List<T> list) {
		Random random = new Random();
		int randomIndex = random.nextInt(list.size());
		return list.get(randomIndex);
	}

	public String randomGradient(String s, boolean bold) {
		return bold
				? LegacyComponentSerializer.legacy('§')
						.serialize(gradient(s, getRandomElement(randomColors1), getRandomElement(randomColors2),
								TextDecoration.BOLD))
				: LegacyComponentSerializer.legacy('§')
						.serialize(gradient(s, getRandomElement(randomColors1), getRandomElement(randomColors2)));

	}

	public static Component gradient(String s, TextColor t1, TextColor t2, TextDecoration... decor) {
		var c = Component.text();
		String[] str = s.split("");
		for (int i = 0; i < str.length; i++)
			c.append(Component.text(str[i]).color(TextColor.lerp(((float) i) / ((float) str.length - 1), t1, t2)));
		return c.build().decorate(decor);

	}

}
