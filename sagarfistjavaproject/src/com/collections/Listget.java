package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Listget {
//get method is list returns element of the specified index;
//return type:E
	public static void main(String[] args) {
		List<String> movies = new ArrayList<>();
		movies.add("fight club");
		movies.add("shashank");
		movies.add("harry poter");
		movies.add("pirates");
		movies.add("scarface");
		movies.add("no way home");
		movies.add("f1");
		System.out.println(movies);
		System.out.println(movies.get(1));
	}

}
