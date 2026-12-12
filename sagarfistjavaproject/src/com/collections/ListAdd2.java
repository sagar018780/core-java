package com.collections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ListAdd2 {
//List is a interface strictly working based on indexes
//List follows insertion order
//List can store homogeneous and heterogeneous data
//Indexes play very important role in list 
	
	public static void main(String[] args) {
//		Creates an empty list with default size 10.
		List<String> names = new CopyOnWriteArrayList<>();
//		names.add(3,"Sagar"); java.lang.IndexOutOfBoundsException:
//		Index: 3, Size: 0
		names.add("David Fincher");
		names.add("Christopher Nolan");
		names.add("Duffer Brothers");
		names.add("James Cameron");
		names.add("Stan lee");
		names.add(3, "Sagar Adepu");
		System.out.println(names);
	}

}
