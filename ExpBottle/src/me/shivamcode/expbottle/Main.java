package me.shivamcode.expbottle;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public String version = "0.0.0";
	public int pricePerBottle = 10;
	private SettingsManager sm;

	@Override
	public void onEnable() {
		sm = SettingsManager.getInstance();
		sm.setup(this);
		version = getDescription().getVersion();
//		getConfig().options().copyDefaults(true);
//		saveDefaultConfig();
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		if (cmd.getName().equalsIgnoreCase("xpbottle")) {
			if (!(sender instanceof Player)) sender.sendMessage("§cYou must be a player to use this!");
			Player p = (Player) sender;
			if (args.length == 1) {
				try {
					int amt = Integer.parseInt(args[0]);
					if (amt > 64)
						p.sendMessage("§cThe max amount of bottles at once is 64.");
					else if (amt * pricePerBottle > Util.getTotalExperience(p))
						p.sendMessage("§cYou don't have enough experience!");
					else {
						int newExp = Util.getTotalExperience(p) - amt * pricePerBottle;
						Util.setTotalExperience(p, newExp);
						ItemStack is = new ItemStack(Material.EXPERIENCE_BOTTLE);
						is.setAmount(amt);
						HashMap<Integer, ItemStack> m = p.getInventory().addItem(is);
						if (!m.isEmpty()) {
							ItemStack i = m.get(0);
							if (i.getType().equals(Material.EXPERIENCE_BOTTLE)) {
								int amt1 = i.getAmount();
								Util.setTotalExperience(p, Util.getTotalExperience(p) + amt1 * pricePerBottle);
								p.sendMessage("§6Your inventory got full so we only could give " + (amt - amt1)
										+ " bottles!");
							} else p.sendMessage("Error: Material is not exp bottle");
						} else {
							p.sendMessage("§aGave " + amt + " bottles to " + p.getDisplayName());
						}
					}
				} catch (NumberFormatException e) {
					p.sendMessage("§cThe amount must be an integer.");
				}
			} else sender.sendMessage("§cUsage: /xpbottle <# of bottles>");
		}
		return true;
	}

}