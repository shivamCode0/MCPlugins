package me.shivamcode.betterexplosions;

import java.util.Random;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public class BetterExplosions extends JavaPlugin implements Listener {

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@SuppressWarnings("deprecation")
	@EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
	public void explode(EntityExplodeEvent e) {
		if (e.isCancelled()) return;
		for (Block b : e.blockList()) {
			Location l = b.getLocation();
			Material m = b.getType();

			if (!(m.equals(Material.TNT))) {
				byte b1 = b.getData();
				b.setType(Material.AIR);

				Random r = new Random();
				float x = (float) (r.nextDouble() - 0.5) * 1.5f;
				float y = (float) (r.nextDouble() - 0.5) * 1.5f;
				float z = (float) (r.nextDouble() - 0.5) * 1.5f;
				FallingBlock fallingBlock = b.getWorld().spawnFallingBlock(l, m, b1);
				fallingBlock.setDropItem(false);
				fallingBlock.setVelocity(new Vector(x, y, z));
			}
		}
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("createexplosion")) {
			if (sender instanceof Player) {
				Player p = (Player) sender;
				if (args.length == 1) {
					try {
						float power = Float.parseFloat(args[0]);
						p.getLocation().getWorld().createExplosion(p.getLocation(), power);
						p.sendMessage("§6Explosion Created!");
					} catch (NumberFormatException e) {
						p.sendMessage("§cInvalid power");
					}
				} else p.sendMessage("§cUsage: /createexplosion <power>");
			} else sender.sendMessage("§cOnly players can execute this command!");
		}

		return true;
	}

}
