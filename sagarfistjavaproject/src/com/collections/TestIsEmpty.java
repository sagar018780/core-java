package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestIsEmpty {

	public static void main(String[] args) {
		Collection<String> c1 = new ArrayList<>();
		c1.add("10");
		c1.add("10");
		c1.add("10");
		c1.add("10");
		c1.add(" ");
		c1.add(null);
		System.out.println(c1.isEmpty());
		System.out.println(c1);
		
		Collection<String> c2 = new ArrayList<>();
		System.out.println(c2.isEmpty());
		System.out.println(c2);
		
		Collection<String> c3 = new ArrayList<>();
		c3.add(null);
		System.out.println(c3.isEmpty());
		System.out.println(c3);

	}

}
