package com.collections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ListAdd {

	public static void main(String[] args) {
		List<String> names = new CopyOnWriteArrayList<>();
		names.add("David Fincher");
		names.add("Christopher Nolan");
		names.add("Duffer Brothers");
		names.add("James Cameron");
		names.add("Stan lee");
		
		System.out.println(names);
		for(String s:names) {
			System.out.println(s);
		}
	}

}
