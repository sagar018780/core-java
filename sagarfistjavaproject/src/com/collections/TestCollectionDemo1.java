package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("luffy");
		boys.add("sanji");
		boys.add("franky");
		boys.add("usop");
		System.out.println(boys);
		System.out.println("_____________________________");
		Collection<String> girls = new ArrayList<>();
		girls.add("nami");
		girls.add("robin");
		girls.add("boa han");
		girls.add("yamato");
		System.out.println(girls);
		System.out.println("_____________________________");
		
		Collection<String> crew = new ArrayList<>();
		crew.addAll(boys);
		crew.addAll(girls);
		boys.clear();
		System.out.println(crew);
		System.out.println("_____________________________");
		System.out.println(boys);
	}

}
