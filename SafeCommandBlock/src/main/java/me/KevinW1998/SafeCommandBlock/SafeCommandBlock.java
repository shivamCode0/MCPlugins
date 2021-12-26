/*
 * Decompiled with CFR 0.137.
 * 
 * Could not load the following classes:
 *  com.comphenix.protocol.PacketType
 *  com.comphenix.protocol.PacketType$Play
 *  com.comphenix.protocol.PacketType$Play$Client
 *  com.comphenix.protocol.ProtocolLibrary
 *  com.comphenix.protocol.ProtocolManager
 *  com.comphenix.protocol.events.PacketAdapter
 *  com.comphenix.protocol.events.PacketContainer
 *  com.comphenix.protocol.events.PacketEvent
 *  com.comphenix.protocol.events.PacketListener
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockState
 *  org.bukkit.block.CommandBlock
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginDescriptionFile
 *  org.bukkit.plugin.java.JavaPlugin
 */
package me.KevinW1998.SafeCommandBlock;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketListener;
import java.util.List;
import java.util.logging.Logger;
import me.KevinW1998.SafeCommandBlock.CommandPacketParser;
import me.KevinW1998.SafeCommandBlock.ConfigManager;
import me.KevinW1998.SafeCommandBlock.SafeCommandUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.CommandBlock;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;

public class SafeCommandBlock
extends JavaPlugin {
    public static final Logger logger = Logger.getLogger("Minecraft");
    public static SafeCommandBlock plugin;
    public ProtocolManager pm;
    public ConfigManager ConfigSafeCommandBlock = new ConfigManager(this);
    public static final String NEED_LOOK_TO_BLOCK_ERRMSG;
    public String BlockMustName = (Object)ChatColor.RED + "You need to look at the command block to set the command!";

    static {
        NEED_LOOK_TO_BLOCK_ERRMSG = (Object)ChatColor.RED + "You need to look at the command block to set the command!";
    }

    public void onLoad() {
        this.pm = ProtocolLibrary.getProtocolManager();
        this.pm.addPacketListener((PacketListener)new PacketAdapter((Plugin)this, new PacketType[]{PacketType.Play.Client.CUSTOM_PAYLOAD}){

            public void onPacketReceiving(PacketEvent event) {
                PacketContainer pack = event.getPacket();
                Player p = event.getPlayer();
                if (CommandPacketParser.isCommandBlockPacket(pack)) {
                    event.setCancelled(true);
                    if (p.hasPermission("SafeCommandBlock.access") || p.isOp()) {
                        String Cmd = CommandPacketParser.getCmd(pack);
                        String RootCmd = SafeCommandUtils.getRootCmd(Cmd);
                        if (p.hasPermission("SafeCommandBlock.color") || p.isOp()) {
                            Cmd = SafeCommandUtils.replaceColorCode(Cmd);
                        }
                        if (p.hasPermission("SafeCommandBlock.bypass") || p.isOp()) {
                            SafeCommandBlock.this.setCommandFromPlayer(p, Cmd, true);
                            return;
                        }
                        if (SafeCommandBlock.this.ConfigSafeCommandBlock.hasWorldWhitelist && !SafeCommandBlock.this.ConfigSafeCommandBlock.FilterWorlds.contains(p.getWorld().getName())) {
                            p.sendMessage((Object)ChatColor.GOLD + p.getWorld().getName() + (Object)ChatColor.RED + " is not whitelisted! You cannot use command blocks in this world!");
                            return;
                        }
                        if (Cmd == null || Cmd.equalsIgnoreCase("")) {
                            SafeCommandBlock.this.ResetCommand(p);
                            return;
                        }
                        if (RootCmd == null || RootCmd.equalsIgnoreCase("")) {
                            p.sendMessage((Object)ChatColor.RED + "You command was wrong formatted!");
                            return;
                        }
                        if (SafeCommandBlock.this.ConfigSafeCommandBlock.isBlacklist) {
                            if (SafeCommandBlock.this.ConfigSafeCommandBlock.Filter.contains(RootCmd)) {
                                p.sendMessage((Object)ChatColor.RED + "You cannot use command " + (Object)ChatColor.GOLD + RootCmd);
                                return;
                            }
                        } else if (!SafeCommandBlock.this.ConfigSafeCommandBlock.Filter.contains(RootCmd)) {
                            p.sendMessage((Object)ChatColor.RED + "You cannot use command " + (Object)ChatColor.GOLD + RootCmd);
                            return;
                        }
                        SafeCommandBlock.this.setCommandFromPlayer(p, Cmd, true);
                    } else {
                        p.sendMessage((Object)ChatColor.RED + "You do not have permissions to access command blocks!");
                    }
                }
            }
        });
    }

    public void onEnable() {
        PluginDescriptionFile pdfFile = this.getDescription();
        logger.info(String.valueOf(pdfFile.getName()) + " Version " + pdfFile.getVersion() + " Has Been Enabled!");
        this.ConfigSafeCommandBlock.rl();
    }

    public void onDisable() {
        PluginDescriptionFile pdfFile = this.getDescription();
        logger.info(String.valueOf(pdfFile.getName()) + " Has Been Disabled!");
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (label.equalsIgnoreCase("resetcommand")) {
                if (p.hasPermission("SafeCommandBlock.resetCommand") || p.isOp()) {
                    this.ResetCommand(p);
                } else {
                    p.sendMessage((Object)ChatColor.RED + "You do not have the permission to use this command!");
                }
            } else if (label.equalsIgnoreCase("setcommandname")) {
                if (args.length == 1) {
                    if (p.hasPermission("SafeCommandBlock.setCommandName") || p.isOp()) {
                        this.setNameFromPlayer(p, args[0], true);
                    } else {
                        p.sendMessage((Object)ChatColor.RED + "You do not have the permission to use this command!");
                    }
                } else if (args.length == 0) {
                    if (p.hasPermission("SafeCommandBlock.setCommandName") || p.isOp()) {
                        this.ResetName(p);
                    } else {
                        p.sendMessage((Object)ChatColor.RED + "You do not have the permission to use this command!");
                    }
                }
            } else if (label.equalsIgnoreCase("setcommand")) {
                if (args.length >= 1) {
                    if (p.hasPermission("SafeCommandBlock.setCommand") || p.isOp()) {
                        String cmd = "";
                        String rootCmd = args[0];
                        for (int i = 0; i < args.length; ++i) {
                            cmd = String.valueOf(cmd) + " " + args[i];
                        }
                        cmd = cmd.substring(1);
                        cmd = SafeCommandUtils.replaceColorCode(cmd);
                        if (p.hasPermission("SafeCommandBlock.color") || p.isOp()) {
                            cmd = SafeCommandUtils.replaceColorCode(cmd);
                        }
                        if (p.hasPermission("SafeCommandBlock.bypass") || p.isOp()) {
                            this.setCommandFromPlayer(p, cmd, true);
                            return false;
                        }
                        if (this.ConfigSafeCommandBlock.hasWorldWhitelist && !this.ConfigSafeCommandBlock.FilterWorlds.contains(p.getWorld().getName())) {
                            p.sendMessage((Object)ChatColor.GOLD + p.getWorld().getName() + (Object)ChatColor.RED + " is not whitelisted! You cannot use command blocks in this world!");
                            return false;
                        }
                        if (cmd == null || cmd.equalsIgnoreCase("")) {
                            this.ResetCommand(p);
                            return false;
                        }
                        if (rootCmd == null || rootCmd.equalsIgnoreCase("")) {
                            p.sendMessage((Object)ChatColor.RED + "You command was wrong formatted!");
                            return false;
                        }
                        if (this.ConfigSafeCommandBlock.isBlacklist) {
                            if (this.ConfigSafeCommandBlock.Filter.contains(rootCmd)) {
                                p.sendMessage((Object)ChatColor.RED + "You cannot use command " + (Object)ChatColor.GOLD + rootCmd);
                                return false;
                            }
                        } else if (!this.ConfigSafeCommandBlock.Filter.contains(rootCmd)) {
                            p.sendMessage((Object)ChatColor.RED + "You cannot use command " + (Object)ChatColor.GOLD + rootCmd);
                            return false;
                        }
                        this.setCommandFromPlayer(p, cmd, true);
                    } else {
                        p.sendMessage((Object)ChatColor.RED + "You do not have the permission to use this command!");
                    }
                }
            } else if (label.equalsIgnoreCase("scbreload") && (p.hasPermission("SafeCommandBlock.reload") || p.isOp())) {
                this.reloadConfig();
                this.ConfigSafeCommandBlock.rl();
                p.sendMessage((Object)ChatColor.GREEN + "Reloaded config & filter of Safe Command Block");
            }
        } else if (label.equalsIgnoreCase("scbreload")) {
            this.reloadConfig();
            this.ConfigSafeCommandBlock.rl();
            sender.sendMessage((Object)ChatColor.GREEN + "Reloaded config & filter of Safe Command Block");
        } else {
            sender.sendMessage((Object)ChatColor.RED + "You must be a Player to execute this command!");
        }
        return false;
    }

    public void ResetCommand(Player p) {
        if (this.setCommandFromPlayer(p, "", false)) {
            p.sendMessage((Object)ChatColor.GREEN + "Reset Command");
        }
    }

    @SuppressWarnings("deprecation")
	public boolean setCommandFromPlayer(Player p, String Command2, boolean printNotify) {
        Block seeBlock = SafeCommandUtils.getTargetBlock(p, 200);
        if (seeBlock.getType() != Material.COMMAND_BLOCK || seeBlock.getType() != Material.REPEATING_COMMAND_BLOCK || seeBlock.getType() != Material.CHAIN_COMMAND_BLOCK || seeBlock.getType() != Material.LEGACY_COMMAND) {
            p.sendMessage(NEED_LOOK_TO_BLOCK_ERRMSG);
            return false;
        }
        if (seeBlock.getState() instanceof CommandBlock) {
            CommandBlock ccBlockCmd = (CommandBlock)seeBlock.getState();
            ccBlockCmd.setCommand(Command2);
            ccBlockCmd.update(true);
            if (printNotify) {
                p.sendMessage((Object)ChatColor.GREEN + "Set Command: \"" + (Object)ChatColor.GOLD + Command2 + (Object)ChatColor.GREEN + "\"!");
            }
        } else {
            p.sendMessage(NEED_LOOK_TO_BLOCK_ERRMSG);
            return false;
        }
        return true;
    }

    public void ResetName(Player p) {
        if (this.setNameFromPlayer(p, null, false)) {
            p.sendMessage((Object)ChatColor.GREEN + "Reset Name");
        }
    }

    public boolean setNameFromPlayer(Player p, String Name, boolean printNotify) {
        Block seeBlock = SafeCommandUtils.getTargetBlock(p, 200);
        if (seeBlock.getType() != Material.COMMAND_BLOCK || seeBlock.getType() != Material.REPEATING_COMMAND_BLOCK || seeBlock.getType() != Material.CHAIN_COMMAND_BLOCK || seeBlock.getType() != Material.LEGACY_COMMAND) {
            p.sendMessage(this.BlockMustName);
            return false;
        }
        if (seeBlock.getState() instanceof CommandBlock) {
            CommandBlock ccBlockCmd = (CommandBlock)seeBlock.getState();
            ccBlockCmd.setName(Name);
            ccBlockCmd.update(true);
            if (printNotify) {
                p.sendMessage((Object)ChatColor.GREEN + "Set Name: \"" + (Object)ChatColor.GOLD + Name + (Object)ChatColor.GREEN + "\"!");
            }
        } else {
            p.sendMessage(this.BlockMustName);
            return false;
        }
        return true;
    }

}

