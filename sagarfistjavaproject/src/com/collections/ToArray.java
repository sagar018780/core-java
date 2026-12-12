7package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ToArray {
//	return type :Object[]
// by using toArray() method return the array converted from collection 
	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();

		boys.add("luffy");
		boys.add("sanji");
		boys.add("franky");
		boys.add("usop");

//		System.out.println(boys);

		Collection<String> girls = new ArrayList<>();

		girls.add("nami");
		girls.add("robin");
		girls.add("boa han");
		girls.add("yamato");

//		System.out.println(girls);

		Object[] obj = girls.toArray();
		for (Object o : obj) {
			System.out.println(o);
		}

// by using toArray() method return the array containing all the 
//		elements from collection 

		System.out.println("________________");
		String[] str = girls.toArray(new String[girls.size()]);
		for (String s : str) {
			System.out.println(s);
// by using toArray() method return the array containing all the 
//elements from collection the return of array is the specified return type
		}
	}

}
