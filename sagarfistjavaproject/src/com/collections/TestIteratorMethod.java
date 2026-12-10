package com.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

public class TestIteratorMethod {

	public static void main(String[] args) {
		System.out.println("main method started");
		Collection<String> names = new Vector<>();
		names.add("Sagar");
		names.add("Tobi");
		names.add("Naruto");
		names.add("Jiraya");
		names.add("Sasuke");
		names.add("Kakashi");

		/// How to represent the collection data one after other?

		// for each loop is used to represent the data after the other
//		for (String i : names) {
//			System.out.println(i);
//		}

		/// for each loop introduced in java 1.5 how java users used to represent
		/// that time?

		// using iterator() method in interface: returns Iterator interface in that
		// interface we have for each method
//		and hasNext() , next(), remove() methods
//		hasNext() -> returns boolean checks whether next element is present or not
//		next()->returns E (object reference) if element is present next() method  returns
//		remove()->returns void used to remove data element

		Iterator<String> nm = names.iterator();

		while (nm.hasNext()) {
			String name = nm.next();

			if (name.equals("Sagar")) {
				nm.remove();
			} else {
				System.out.println(name);
			}

		}
	}

}
