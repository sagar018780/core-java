package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestMap {

	public static void main(String[] args) {
		Map<String, String> mp = new HashMap<>();
		mp.put("AP", "AndraPradesh");
		mp.put("TG", "Telanagana");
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
		mp.put("BR", "Bihar");
		mp.put("WB", "West Bengal");
		mp.put("OD", "Odisha");
		mp.put("PB", "Punjab");
		mp.put("HR", "Haryana");
		mp.put("HP", "Himachal Pradesh");
		
		
		System.out.println(mp);
	}

}
