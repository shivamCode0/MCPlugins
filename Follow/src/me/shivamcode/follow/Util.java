package me.shivamcode.follow;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Util {
	public static <K, T> List<K> findKeys(Map<K, T> map, T value) {
		List<K> l = new ArrayList<K>();
		map.forEach((K k, T v) -> {
			if (value.equals(v)) l.add(k);
		});
		return l;
	}
}
