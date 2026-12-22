package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TestConCurrentHashMapDemo {

	public static void main(String[] args) {

		Map<String, String> mp = new HashMap<>();
		mp.put("AP", "AndraPradesh");
		mp.put("TG", "Telanagana");
		mp.put("TN", "TamilNadu");
//
//		Set<Entry<String, String>> entries = mp.entrySet();
//		for (Entry<String, String> entry : entries) {
//			System.out.println(entry.getKey() + "->" + entry.getValue());
////			mp.put("nt","nothing"); java.util.ConcurrentModificationException
//		}
		
		Map<String, String> chm = new ConcurrentHashMap<>();
		chm.put("AP", "AndraPradesh");
		chm.put("TG", "Telanagana");
		chm.put("TN", "TamilNadu");

		Set<Entry<String, String>> entries1 = mp.entrySet();
		for (Entry<String, String> entry : entries1) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
			chm.put("nt","nothing"); 
		}
		System.out.println(chm);
	}

}
