package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestContains {

	public static void main(String[] args) {
		Collection<String> anime = new ArrayList<>();
		anime.add("Naruto");
		anime.add("One");
		anime.add("DragonBall");
		anime.add("Bleach");
		anime.add(null);
		System.out.println(anime);
		System.out.println(anime.contains("Naruto"));
		System.out.println(anime.contains("naruto"));
		System.out.println(anime.contains(null));

	}

}
