package me.shivamcode.ecoskillshelper.commands;

import java.util.List;

import org.bukkit.command.CommandSender;

import me.shivamcode.ecoskillshelper.InvalidFieldException;
import me.shivamcode.ecoskillshelper.UsageException;

public abstract class AbstractCommand {

	private String name, desc, args;

	public AbstractCommand(String name, String desc, String args) {
		this.name = name;
		this.desc = desc;
		this.args = args;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return desc;
	}

	public String getArgs() {
		return args;
	}

	public abstract void run(CommandSender sender, List<String> args) throws InvalidFieldException, UsageException;

	public List<String> tabComplete(List<String> args) {
		return null;
	}
}
