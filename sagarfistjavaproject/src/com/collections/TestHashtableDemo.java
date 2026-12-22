package com.collections;

import java.util.Hashtable;
import java.util.Map;

public class TestHashtableDemo {

	public static void main(String[] args) {
		Map<String, String> mp = new Hashtable<>();
		mp.put("AP", "AndraPradesh");
		mp.put("TG", "Telanagana");
		mp.put("TN", "TamilNadu");
		mp.put("AP", "Andhra Pradesh");
		mp.put("TG", "Telangana");
		mp.put("TN", "Tamil Nadu");
		mp.put("KA", "Karnataka");
		mp.put("KL", "Kerala");
		mp.put("MH", "Maharashtra");
//		mp.put(null, "Maharashtra"); java.lang.NullPointerException
		mp.put("MH", null);  //java.lang.NullPointerException
		
	}

}
