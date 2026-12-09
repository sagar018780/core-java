package com.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class TestDemo12 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 1, 2 };

		Set<Integer> s = new HashSet<>();

		for (int n : arr) {
           s.add(n);
		}
          System.out.println(s);
	}

}
