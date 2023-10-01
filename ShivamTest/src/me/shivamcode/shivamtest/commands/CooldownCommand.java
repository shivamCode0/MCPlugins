package me.shivamcode.shivamtest.commands;

import java.util.List;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import me.shivamcode.shivamtest.InvalidFieldException;
import me.shivamcode.shivamtest.TestNMS;
import me.shivamcode.shivamtest.UsageException;

public class CooldownCommand extends AbstractCommand {

	public CooldownCommand() {
		super("cooldown", "cooldown current item", "<player>");
	}

	@Override
	public void run(CommandSender sender, List<String> args) throws UsageException, InvalidFieldException {

		var p = (Player) sender;
		try {
			(new TestNMS()).sendCooldown(p, 100);
		} catch (Exception e) {
			e.printStackTrace();
			throw new InvalidFieldException("internal class error, check console");
		}
		p.sendMessage("done");

	}

}
