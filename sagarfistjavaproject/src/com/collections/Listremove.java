package com.collections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Listremove {

	public static void main(String[] args) {
		List<String> names = new CopyOnWriteArrayList<>();
		
		names.add("David Fincher");
		names.add("Christopher Nolan");
		names.add("Duffer Brothers");
		names.add("James Cameron");
		names.add("Stan lee");
		names.add(3, "Sagar Adepu");
		
		System.out.println(names.remove("Stan lee"));
		System.out.println(names);
		System.out.println(names.remove(2));
		System.out.println(names);

	}

}
