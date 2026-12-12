package com.collections;

import java.util.ArrayList;
import java.util.List;

public class ListSet {
//set method Return type: E
// replaces the specified position in this list with specified element
	public static void main(String[] args) {
		List<Object> ls = new ArrayList<>();
		ls.add(10);
		ls.add(20);
		ls.add("sagar");
		ls.add(30);
		ls.add(40);
		ls.add(50);
		ls.add(60);
		ls.add(70);
		System.out.println(ls);
		System.out.println(ls.get(1));
		System.out.println(ls.get(3));
		System.out.println(ls.set(2, 25));
		System.out.println(ls);
	}

}
