package me.shivamCode.potion;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PotionTest extends JavaPlugin implements Listener {

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("potiontest")) {
			try {
				String potType = args[0];
				int dur = 5;
				int power = 0;
				if (args.length > 1) dur = Integer.parseInt(args[1]);
				if (args.length > 2) power = Integer.parseInt(args[2]);

				ItemStack itemStack = new ItemStack(Material.SPLASH_POTION);
				PotionMeta potionMeta = (PotionMeta) itemStack.getItemMeta();

				potionMeta.addCustomEffect(new PotionEffect(PotionEffectType.getByName(potType), 20 * dur, power),
						true);

				itemStack.setItemMeta(potionMeta);
				itemStack.setType(Material.LINGERING_POTION);

				for (Player p : Bukkit.getOnlinePlayers()) {
					ThrownPotion thrownPotion = (ThrownPotion) p.getLocation().getWorld().spawnEntity(p.getLocation(),
							EntityType.SPLASH_POTION);
					thrownPotion.setItem(itemStack);
					thrownPotion.setGravity(false);
				}

			} catch (Exception e) {
				e.printStackTrace();
				sender.sendMessage("§cError: " + e.toString());
			}
		}

		return true;
	}

}
