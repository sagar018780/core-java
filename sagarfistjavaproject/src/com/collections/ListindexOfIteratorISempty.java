package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListindexOfIteratorISempty {
///  indexOf() Return type :int
//	returns the index position of specified element
	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();
		num.add(12);
		num.add(18);
		num.add(19);
		num.add(15);
		num.add(19);
		num.add(14);
		num.add(15);
		num.add(19);
		System.out.println(num.indexOf(19));

		List<Integer> num2 = new ArrayList<>();

///lastIndexOf() method Return Type:int
//returns the index position of last occurrence of an element in this List
		System.out.println(num.lastIndexOf(19));
		System.out.println(num.lastIndexOf(19));

///    isEmpty() returns true if the List is empty or returns false if the List is not empty
		System.out.println(num.isEmpty());
		System.out.println(num2.isEmpty());

///		iterator() is a method from Iterator Interface
//		used to represent a Object before for each loop
//		returns the iterator over the elements in this list in proper sequence
		Iterator<Integer> n = num.iterator();
		while (n.hasNext()) {
			System.out.println(n.next());
		}

		System.out.println("*****************");

///		    returns an list iterator over the elements in this List
		Iterator<Integer> n1 = num.listIterator();
		while (n1.hasNext()) {
			System.out.println(n1.next());
		}
		System.out.println("*************");
///	    returns an listIterator over the elements in this list
//		starting from specified position	
		Iterator<Integer> n2 = num.listIterator(3);
		while (n2.hasNext()) {
			System.out.println(n2.next());
		}

	}
}
