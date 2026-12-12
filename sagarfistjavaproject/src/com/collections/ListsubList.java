package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListsubList {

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

		System.out.println(num);
		System.out.println(num.size());

		List<Integer> sl = num.subList(2, num.size());
		System.out.println(sl);

		sl.add(40);
		sl.add(40);
		sl.add(40);
		System.out.println(num);

		Object[] arr = num.toArray();
		System.out.print(Arrays.toString(arr));

		Integer[] l = num.toArray(new Integer[10]);
		for (int n : l) {
			System.out.println(n);
		}
	}

}
