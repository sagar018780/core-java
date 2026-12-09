package com.collections;

import java.util.Collection;
import java.util.LinkedHashSet;

public class TestChar {

	public static void main(String[] args) {
		Collection<Character> c5 = new LinkedHashSet<>();
           c5.add('A');
           c5.add('2');
           c5.add('C');
           c5.add('D');
           c5.add('.');
           c5.add('@');
           c5.add('%');
           System.out.println(c5);
	}

}
