package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Task3 {

	public static void main(String[] args) {

		Map<String, String> mp = new HashMap<>();

		mp.put("AP", "AndraPradesh");
		mp.put("TG", "Telangana");
		mp.put("TN", "TamilNadu");
		mp.put("AP", "Andhra Pradesh");
		mp.put("TS", "Telangana");
		mp.put("TN", "Tamil Nadu");

		Map<String, Integer> mp1 = new HashMap<>();

		for (String s : mp.values()) {
			if (!mp1.containsKey(s)) {
				mp1.put(s, 1);
			} else {
				mp1.put(s, mp1.get(s) + 1);
			}
		}
		System.out.println(mp1);

		for (String string : mp1.keySet()) {
			if (mp1.get(string) > 1) {
				System.out.println(string + " is duplicate values ");
			}
		}

	}

}
