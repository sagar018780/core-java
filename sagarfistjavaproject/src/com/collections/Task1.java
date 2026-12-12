package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Task1 {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(11);
		numbers.add(12);
		numbers.add(13);
		numbers.add(15);

		for (int i = numbers.get(0); i <= numbers.get(numbers.size() - 1); i++) {
			if (!numbers.contains(i)) {
				System.out.println(i);
			}
		}
	}

}
