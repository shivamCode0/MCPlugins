package me.shivamCode.cmdtest;

import java.lang.reflect.Method;
import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Util {

	public static String methodToStringNicely(Method m) {
		StringBuilder sb = new StringBuilder();
		sb.append(m.getReturnType().getSimpleName() + " " + m.getName() + "(");

		for (int i = 0; i < m.getParameterTypes().length; i++) {
			Class<?> c = m.getParameterTypes()[i];
			sb.append((i > 0 ? ", " : "") + c.getSimpleName());
		}
		sb.append(")");
		return sb.toString();
	}

	public static void printMethodUsage(Player p, String method) {
		printMethodUsage(p, method, false);
	}

	public static void printMethodUsage(Player p, String method, boolean exactMatch) {

		Method[] methods = Player.class.getMethods();

		p.sendMessage(ChatColor.DARK_GREEN + "Usage:");
		for (Method m : methods)
			if (method.equals("*")
					|| (exactMatch ? m.getName().contains(method) : m.getName().equalsIgnoreCase(method))) {

				p.sendMessage("" + ChatColor.DARK_GRAY + "> " + ChatColor.DARK_AQUA + ChatColor.BOLD
						+ methodToStringNicely(m));
			}
	}

	public static Class<?>[] getTypes(List<Object> l) {
		Class<?>[] argTypes = new Class<?>[l.size()];

		for (int i = 0; i < l.size(); i++)
			argTypes[i] = l.get(i).getClass();

		return argTypes;
	}

	public static String[] typesToStrings(Class<?>[] types) {
		String[] names = new String[types.length];
		for (int i = 0; i < types.length; i++)
			names[i] = types[i].getSimpleName();

		return names;
	}

	public static String join(String[] aArr, String sSep) {
		StringBuilder sbStr = new StringBuilder();
		for (int i = 0, il = aArr.length; i < il; i++) {
			if (i > 0)
				sbStr.append(sSep);
			sbStr.append(aArr[i]);
		}
		return sbStr.toString();
	}

	public static String representList(List<Object> l) {
		String[] l2 = new String[l.size()];

		for (int i = 0; i < l.size(); i++) {
			Object o = l.get(i);
			l2[i] = ((o instanceof String) ? "\"" + ((String) o) + "\"" : o.toString());

		}

		return join(l2, ", ");
	}
}
