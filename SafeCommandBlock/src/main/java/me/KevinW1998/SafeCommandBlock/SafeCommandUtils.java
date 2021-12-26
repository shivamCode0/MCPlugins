/*
 * Decompiled with CFR 0.137.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package me.KevinW1998.SafeCommandBlock;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class SafeCommandUtils {
    public static Block getTargetBlock(Player player, int range) {
        Location loc = player.getEyeLocation();
        Vector dir = loc.getDirection().normalize();
        Block b = null;
        for (int i = 0; i <= range; ++i) {
            b = loc.add(dir).getBlock();
            if (b.getType() != Material.AIR) break;
        }
        return b;
    }

    public static void copy(InputStream in, File file) {
        try {
            int len;
            FileOutputStream out = new FileOutputStream(file);
            byte[] buf = new byte[1024];
            while ((len = in.read(buf)) > 0) {
                ((OutputStream)out).write(buf, 0, len);
            }
            ((OutputStream)out).close();
            in.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String replaceColorCode(String str) {
        String res = str.replace("&0", "" + (Object)ChatColor.BLACK).replace("&1", "" + (Object)ChatColor.DARK_BLUE);
        res = res.replace("&2", "" + (Object)ChatColor.DARK_GREEN).replace("&3", "" + (Object)ChatColor.DARK_AQUA);
        res = res.replace("&4", "" + (Object)ChatColor.DARK_RED).replace("&5", "" + (Object)ChatColor.DARK_PURPLE);
        res = res.replace("&6", "" + (Object)ChatColor.GOLD).replace("&7", "" + (Object)ChatColor.GRAY);
        res = res.replace("&8", "" + (Object)ChatColor.DARK_GRAY).replace("&9", "" + (Object)ChatColor.BLUE);
        res = res.replace("&a", "" + (Object)ChatColor.GREEN).replace("&b", "" + (Object)ChatColor.AQUA);
        res = res.replace("&c", "" + (Object)ChatColor.RED).replace("&d", "" + (Object)ChatColor.LIGHT_PURPLE);
        res = res.replace("&e", "" + (Object)ChatColor.YELLOW).replace("&f", "" + (Object)ChatColor.WHITE);
        res = res.replace("&l", "" + (Object)ChatColor.BOLD).replace("&m", "" + (Object)ChatColor.STRIKETHROUGH);
        res = res.replace("&n", "" + (Object)ChatColor.UNDERLINE).replace("&o", "" + (Object)ChatColor.ITALIC);
        res = res.replace("&n", "" + (Object)ChatColor.RESET);
        return res;
    }

    public static String getRootCmd(String cmd) {
        if (cmd.startsWith("/")) {
            cmd = cmd.substring(1);
        }
        return cmd.split(" ")[0];
    }
}

