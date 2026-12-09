package com.collections;

import java.util.Collection;
import java.util.LinkedList;

public class TestDemo2 {

	public static void main(String[] args) {
		Collection<Object> C2 = new LinkedList<>();
		C2.add(1);
		C2.add("sagar");
		C2.add(2.4F);
		C2.add(89.89);
		System.out.println(C2);
	}

}
