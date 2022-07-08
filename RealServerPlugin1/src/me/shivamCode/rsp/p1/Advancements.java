package me.shivamCode.rsp.p1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.javatuples.Pair;

import me.croabeast.advancementinfo.AdvancementInfo;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.HoverEvent.Action;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class Advancements implements Listener {

	private SettingsManager sm;
	private Main pl;

	private Map<UUID, List<Pair<String, String>>> advMap = new HashMap<UUID, List<Pair<String, String>>>();

	public Advancements(Main p) {
		this.pl = p;
		this.sm = SettingsManager.getInstance();
		new BukkitRunnable() {
			@Override
			public void run() {
				List<UUID> toRemove = new ArrayList<UUID>();
				for (var u : advMap.keySet()) {
					Player p = Bukkit.getPlayer(u);
					if (p != null) {
						showAdv(p);
						toRemove.add(u);
					}
				}
				advMap.keySet().removeAll(toRemove);
			}
		}.runTaskTimer(pl, 10L, 1200L);
	}

	private void showAdv(Player p) {
		var l = advMap.get(p.getUniqueId());

		if (l.size() == 0) return;

		var pressToView = Component.text().content("Press").color(TextColor.color(77, 255, 249))
				.append(Component.space())
				.append(Component.keybind("key.advancements").color(TextColor.color(216, 222, 33)))
				.append(Component.space()).append(Component.text("to view advancement menu"))
				.color(TextColor.color(77, 255, 249));

		if (l.size() == 1) {
			String title = l.get(0).getValue0();
			String desc = l.get(0).getValue1();

			var comp = Component.text().append(p.displayName()).append(Component.space()).append(
					gradient("has made the advancement", TextColor.color(195, 251, 255), TextColor.color(123, 147, 209))
							.hoverEvent(HoverEvent.hoverEvent(Action.SHOW_TEXT, pressToView.build()))
							.append(Component.space())
							.append(Component.text("[" + title + "]")
									.hoverEvent(HoverEvent.hoverEvent(Action.SHOW_TEXT,
											Component.text(desc).append(Component.newline())
													.append(pressToView.build()))))
							.color(TextColor.color(33, 222, 143)));
			Bukkit.broadcast(comp.build());
		} else {
			var advListComp = Component.text().append(pressToView.build()).append(Component.newline());
			int size = l.size();
			for (var p1 : l) {
				String title = p1.getValue0();
				String desc = p1.getValue1();
				advListComp.append(Component.newline())
						.append(Component.text("[" + title + "]").color(TextColor.color(33, 222, 143)));
				advListComp
						.append((size > 8 ? Component.text(" - ") : Component.newline()).append(Component.text(desc)));
				if (size < 5) advListComp.append(Component.newline());
			}
			var comp = Component.text().append(p.displayName()).append(Component.space())
					.append(gradient("has made " + l.size() + " advancements!", TextColor.color(195, 251, 255),
							TextColor.color(123, 147, 209))
									.append(Component.text(" (Hover to view)").color(TextColor.color(33, 222, 143)))
									.hoverEvent(HoverEvent.hoverEvent(Action.SHOW_TEXT, advListComp.build())));
			Bukkit.broadcast(comp.build());

		}
	}

	@EventHandler
	public void on(PlayerAdvancementDoneEvent e) {
		var p = e.getPlayer();
		var adv = e.getAdvancement();
		var advInfo = new AdvancementInfo(adv);
		var title = advInfo.getTitle();
		var desc = advInfo.getDescription();

		if (title == null) return;
		var oldList = advMap.get(p.getUniqueId());
		if (oldList == null) oldList = new ArrayList<Pair<String, String>>();
		oldList.add(Pair.with(title, desc));
		advMap.put(p.getUniqueId(), oldList);
	}

	public static Component gradient(String s, TextColor t1, TextColor t2, TextDecoration... decor) {
		var c = Component.text();
		String[] str = s.split("");
		for (int i = 0; i < str.length; i++)
			c.append(Component.text(str[i]).color(TextColor.lerp(((float) i) / ((float) str.length - 1), t1, t2)));
		return c.build().decorate(decor);

	}
}
