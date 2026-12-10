package com.collections;

import java.util.Collection;
import java.util.LinkedList;

public class TestRemoveAll {
//returns default boolean
//	used to remove all elements from the collection or 
//	when a collections framework contains multiple collections removeAll method can remove specific 
//	collection where clear() method can not remove specific collection
	public static void main(String[] args) {
		System.out.println("main method started");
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
		
		Collection<String> crew = new LinkedList<String>();
		crew.addAll(boys);
		crew.addAll(girls);
		System.out.println(crew);
		crew.removeAll(girls);
		System.out.println(crew);
	}

}
