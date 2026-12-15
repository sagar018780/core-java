package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class RetainAll {

	public static void main(String[] args) {
		Collection<String> fruits = new ArrayList<>();
		fruits.add("mango");
		fruits.add("apple");
		fruits.add("musk melon");
		fruits.add("water melon");
		fruits.add("grapes");
		fruits.add("banana");

		Collection<String> vegtables = new ArrayList<>();
		vegtables.add("tomato");
		vegtables.add("banana");
		vegtables.add("brinjal");
		vegtables.add("ivy");
		vegtables.add("ladies finger");
		vegtables.add("beens");
		
//		retains only the elements in this collection that are contained
//		in the specified collection (optional operation). In other words,
//		removes from this collection all of its elements that are not 
//		contained in the specified collection.
		System.out.println(fruits.retainAll(vegtables));
	}

}
