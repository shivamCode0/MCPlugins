package me.shivamCode.chat;

import org.apache.commons.lang.StringUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatTest extends JavaPlugin implements Listener {

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {

		if (cmd.getName().equalsIgnoreCase("chatgradient")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("Only players can use this!");
				return true;
			}
			Player p = (Player) sender;
			if (args.length < 3) {
				p.sendMessage("§cUsage: /chatgradient <color1> <color2> <message>");
			} else {
				String color1 = args[0];
				String color2 = args[1];

				if (color1.startsWith("#")) color1 = color1.substring(1);
				if (color2.startsWith("#")) color2 = color2.substring(1);

				String message = StringUtils.join(args, " ", 2, args.length);

				try {
					final double[] c1 = Util.convertFloatsToDoubles(Util.RGBtoHSV(color1));
					final double[] c2 = Util.convertFloatsToDoubles(Util.RGBtoHSV(color2));

					final char[] messageChars = message.toCharArray();

					StringBuilder finalMessage = new StringBuilder();

					for (int i = 0; i < messageChars.length; i++) {
						double progress = ((double) i) / ((double) messageChars.length);
						double antiprogress = 1.0d - progress;
//						p.sendMessage("" + (c1[0] * antiprogress + c2[0] * progress));
//						p.sendMessage("" + progress + " " + antiprogress);
//						p.sendMessage("" + c1[0] * antiprogress);
//						double[] temphsv = { //
//								c1[0] * antiprogress + c2[0] * progress, //
//								c1[1] * antiprogress + c2[1] * progress, //
//								c1[2] * antiprogress + c2[2] * progress };
//						String tempColor = Util.hsvToRgb(temphsv[0], temphsv[1], temphsv[2]);
						String tempColor = Util.hsvToRgb(c1[0] * antiprogress + c2[0] * progress, //
								c1[1] * antiprogress + c2[1] * progress, //
								c1[2] * antiprogress + c2[2] * progress);
//						p.sendMessage("" + progress + " " + antiprogress);
//						p.sendMessage("c1" + c1[0] + " c2" + c2[0]);
//						p.sendMessage(StringUtils.join(Util.dtos(temphsv), " "));
//						p.sendMessage(tempColor);
//						p.sendMessage("a" + Util.hsvToRgb(0.3401, 0.6020, 0.5647));
//						p.sendMessage("b" + Util.hsvToRgb(0.2834, 0.5017, 0.4705));
//						p.sendMessage("c" + Util.hsvToRgb(0.2267, 0.4013, 0.3764));

//						p.sendMessage(tempColor.toString());
//						p.sendMessage("" + c1[0] * antiprogress + c2[0] * progress);
//						p.sendMessage("" + c1[1] * antiprogress + c2[1] * progress);
//						p.sendMessage("" + c1[2] * antiprogress + c2[2] * progress);
//						p.sendMessage("");
//						float[] temp = Util.RGBtoHSV(color1);

//						p.sendMessage("§3§l" + Util.hsvToRgb(temp[0], temp[1], temp[2]));

						StringBuilder colorCode = new StringBuilder();
						colorCode.append("§x");
						for (char a : tempColor.toCharArray()) colorCode.append("§" + a);
						finalMessage.append(colorCode.toString());
						finalMessage.append(messageChars[i]);
					}

					p.chat(finalMessage.toString());

				} catch (Exception e) {
					p.sendMessage("§cError: " + e.toString());
				}
			}
		}

		return true;
	}

}
