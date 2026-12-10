package com.collections;

import java.util.Collection;
import java.util.LinkedList;

public class TestSize {
// return type:int
// returns the number of elements present in the collection
	public static void main(String[] args) {
		Collection<String> boys = new LinkedList<String>();
		boys.add("Sagar");
		boys.add("Shanks");
		boys.add("Gold D Roger");
		boys.add("White Beard");
		boys.add("Ace");
		boys.add("Luffy");

		Collection<String> girls = new LinkedList<String>();
		girls.add("Kajal");
		girls.add("Mamita");
		girls.add("Anupama");
		girls.add("Shruthi");
		girls.add("Shobita");
		girls.add(null);
		System.out.println(boys.size());
		System.out.println(girls.size());

	}

}
