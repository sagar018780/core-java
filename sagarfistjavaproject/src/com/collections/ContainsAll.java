package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ContainsAll {

	public static void main(String[] args) {
		Collection<String> anime = new ArrayList<>();
		anime.add("Naruto");
		anime.add("One");
		anime.add("DragonBall");
		anime.add("Bleach");
		anime.add(null);
		Collection<String> movie = new ArrayList<>();
		movie.add("fight club");
		movie.add("shashank redemption");
		movie.add("scarface");
		movie.add("obesession");
		Collection<String> ntg = new ArrayList<>();
		
		Collection<String> All = new ArrayList<>();
		All.addAll(anime);
		All.addAll(movie);
		
		System.out.println(All);
		System.out.println(All.contains("fight club"));
		System.out.println(All.containsAll(All));
		System.out.println(All.containsAll(anime));
		System.out.println(All.containsAll(movie));
		System.out.println(All.containsAll(ntg));
	}

}
