package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapMethods {

	public static void main(String[] args) {
		Map<String, String> mp = new HashMap<>();
		mp.put("AP", "AndraPradesh");
		mp.put("TG", "Telangana");
		mp.put("TN", "TamilNadu");
		mp.put("AP", "Andhra Pradesh");
		mp.put("TG", "Telangana");
		mp.put("TN", "Tamil Nadu");
		mp.put("KA", "Karnataka");
		mp.put("KL", "Kerala");
		mp.put("MH", "Maharashtra");
		mp.put("UP", "Uttar Pradesh");
		mp.put("MP", "Madhya Pradesh");
		mp.put("RJ", "Rajasthan");
		mp.put("GJ", "Gujarat");

//		put:
		/// adds entry to the map
		System.out.println(mp.put("DL", "Delhi")); // null
		/// Amaravathi replaces AndraPradesh
		System.out.println(mp.put("AP", "Amaravathi")); // AndraPradesh
		
//		ContainsKey:
		mp.containsKey("TG");  //true
		mp.containsKey("TS");  //false
		
//		ContainsValue:
		System.out.println(mp.containsValue("Telanagana")); //true
		System.out.println(mp.containsValue("Telanagana1"));//false
		
//		entrySet:
//		to Represent the entries as iterator
		Set<Entry<String,String>> entries = mp.entrySet();
		
		for(Entry<String,String> entry : entries ) {
			System.out.println(entry);
		}
		
		for(Entry<String,String> entry : entries ) {
			System.out.println(entry.getKey()+"-"+entry.getValue());
		}
         
//		get(key):
		System.out.println(mp.get("TG")); 
		System.out.println(mp.get("nf")); //null
		
//		getOrDefault: 
		System.out.println(mp.getOrDefault("AS", "Assam")); //Assam
		System.out.println(mp.getOrDefault("TG", "Telugu")); //Telangana
	}

}
