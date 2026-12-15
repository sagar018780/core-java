package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LabTask {

	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(3);
		list1.add(5);

		List<Integer> list2 = new ArrayList<>();
		list2.add(2);
		list2.add(4);
		list2.add(6);

		List<Integer> merge = new ArrayList<>();
		merge.addAll(list1);
		merge.addAll(list2);

		merge.sort(Comparator.naturalOrder());
		System.out.println(merge);
	}

}
