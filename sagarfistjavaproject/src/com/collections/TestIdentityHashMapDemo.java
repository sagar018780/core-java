package com.collections;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class TestIdentityHashMapDemo {

	public static void main(String[] args) {

		String S1 ="java";
		String S2 ="java";

		String str1 = new String("java");
		String str2 = new String("java");
		
		Map<String, String> hm = new HashMap<>();
//         ihm.put(S1, "is simple");
//         ihm.put(S2, "is tough");

		hm.put(str1, "is simple");
		hm.put(str2, "is tough");

		System.out.println("hm :"+hm);
		
		Map<String, String> ihm = new IdentityHashMap<>();
		
		ihm.put(S1, "is simple");
		ihm.put(S2, "is tough");
		
		ihm.put(str1,"is simple");
		ihm.put(str2,"is tough");
		
		System.out.println("ihm :"+ihm);
	}

}
