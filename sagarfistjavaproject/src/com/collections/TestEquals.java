package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.TreeSet;

public class TestEquals {

	public static void main(String[] args) {
		Collection<Integer> C1 = new ArrayList<>();
		C1.add(10);
		C1.add(20);
		Collection<Integer> C2 = new ArrayList<>();
		C2.add(20);
		C2.add(10);

		System.out.println(C1.equals(C2));
		System.out.println(C1.hashCode());
		System.out.println(C2.hashCode());

		Collection<String> C3 = new ArrayList<>();
		C3.add("10");
		C3.add("20");
		Collection<String> C4 = new ArrayList<>();
		C4.add("50");
		C4.add("10");
		System.out.println(C3.equals(C4));
		System.out.println(C3.hashCode());
		System.out.println(C4.hashCode());

		Collection<Character> C5 = new ArrayList<>();
		C5.add('A');
		System.out.println(C5.hashCode());
	}

}
