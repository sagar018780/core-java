package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter sentence :");
		String str = sc.nextLine();
		
		Map<String,Integer> hm = new HashMap<>();
		
		String[] words = str.split(" ");
		
		for(String s :words) {
			hm.put(s,hm.getOrDefault(s,0)+1);
		}
		   System.out.println(hm);
		
	}

}
