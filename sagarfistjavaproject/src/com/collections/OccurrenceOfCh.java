package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

//WAP to print the Occurrence of each Character
//input : java
//output :
//   j=1,
//	 a=2	,
//	 v-1
public class OccurrenceOfCh {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a name :");
		String str = sc.nextLine();

		Map<Character, Integer> map = new HashMap<>();

		char[] ch = str.toCharArray();
//		for (Character c : ch) {
//			if (map.containsKey(c)) {
//				map.put(c, map.get(c) + 1);
//			} else {
//				map.put(c, 1);
//			}
//		}
		for (Character c : ch) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}
		System.out.println(map);

		Set<Entry<Character, Integer>> entries = map.entrySet();
		for (Entry<Character, Integer> entry : entries) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}

	}

}
