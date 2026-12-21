package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/// Fail-fast & Fail Safe?
// when adding elements While Representing the elements using Iterator() or 
// for each loop with ArrayList we get ConcurrentModificationException 
//this behavior is called Fail Fast
//when adding elements While Representing the elements using Iterator() or 
//for each loop with CopyOnWriteArrayList we don't get ConcurrentModificationException
//because CopyOnWriteArrayList methods are Synchronized 
//this behavior is called Fail Safe
/// Vector is also synchronized related so is it also Fail safe?
//NO , because CopyOnWriteArrayList is Working Based on NewCopy not on Original

public class FailFast {

	public static void main(String[] args) {
		List<Integer> ls = new ArrayList<>();
		ls.add(10);
		ls.add(20);
		ls.add(30);
		ls.add(40);
		ls.add(50);
		ls.add(60);

//		Iterator<Integer> i = ls.iterator();
//		while (i.hasNext()) {
//			System.out.println(i.next());
//			ls.add(100);
//		}
//		for (int f : ls) {
//			System.out.println(f);
//			ls.add(100);
//		}

	}

}
