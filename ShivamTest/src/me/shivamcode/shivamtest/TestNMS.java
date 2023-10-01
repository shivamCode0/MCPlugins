package me.shivamcode.shivamtest;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.bukkit.Bukkit;
//import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
//import org.bukkit.craftbukkit.v1_19_R1.entity.CraftPlayer;
//import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

import net.minecraft.network.protocol.game.PacketPlayOutSetCooldown;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.world.item.Item;

public class TestNMS {

	public TestNMS() {

	}

	private Class<?> getNMSClass(String nmsClassString) throws ClassNotFoundException {
		String version = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3] + ".";
		String name = "net.minecraft.server." + version + nmsClassString;
		Class<?> nmsClass = Class.forName(name);
		return nmsClass;
	}

	private Object getConnection(Player player) throws SecurityException, NoSuchMethodException, NoSuchFieldException,
			IllegalArgumentException, IllegalAccessException, InvocationTargetException {
		Method getHandle = player.getClass().getMethod("getHandle");
		Object nmsPlayer = getHandle.invoke(player);
		Field conField = nmsPlayer.getClass().getField("playerConnection");
		Object con = conField.get(nmsPlayer);
		return con;
	}

//	public void sendParticles(Player player, String particle, float x, float y, float z, float xOffset, float yOffset,
//			float zOffset, float data, int amount)
//			throws ClassNotFoundException, SecurityException, NoSuchMethodException, IllegalArgumentException,
//			InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchFieldException {
//		Class<?> packetClass = this.getNMSClass("PacketPlayOutWorldParticles");
//		Constructor<?> packetConstructor = packetClass.getConstructor(String.class, float.class, float.class,
//				float.class, float.class, float.class, float.class, float.class, int.class);
//		Object packet = packetConstructor.newInstance(particle, x, y, z, xOffset, yOffset, zOffset, data, amount);
//		Method sendPacket = getNMSClass("PlayerConnection").getMethod("sendPacket", this.getNMSClass("Packet"));
//		sendPacket.invoke(this.getConnection(player), packet);
//	}

	@SuppressWarnings("deprecation")
	public void sendCooldown(Player player, int i) throws Exception {
		String version = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
		var class_CraftPlayer = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer");
		EntityPlayer cPlayer = (EntityPlayer) class_CraftPlayer.getMethod("getHandle")
				.invoke(class_CraftPlayer.cast(player));

		var class_CraftItemStack = Class.forName("org.bukkit.craftbukkit." + version + ".inventory.CraftItemStack");

		PlayerConnection playerConnection = cPlayer.b;
		Item item = ((net.minecraft.world.item.ItemStack) class_CraftItemStack
				.getMethod("asNMSCopy", org.bukkit.inventory.ItemStack.class).invoke(playerConnection,
						new org.bukkit.inventory.ItemStack(player.getInventory().getItemInMainHand().getType()))).c();
		PacketPlayOutSetCooldown itemPacket = new PacketPlayOutSetCooldown(item, 100);
		playerConnection.a(itemPacket);
	}

//	@SuppressWarnings("deprecation")
//	public void sendCooldown(Player player, int i) throws Exception {
//		Class<?> packetClass = this.getNMSClass("PacketPlayOutSetCooldown");
//		Constructor<?> packetConstructor = packetClass.getConstructor(net.minecraft.world.item.Item.class, int.class);
//		Item item = Item.getById(player.getInventory().getItemInMainHand().getType().getId());
//		Object packet = packetConstructor.newInstance(item, 100);
//		Method sendPacket = getNMSClass("PlayerConnection").getMethod("sendPacket", this.getNMSClass("Packet"));
//		sendPacket.invoke(this.getConnection(player), packet);
//	}
}