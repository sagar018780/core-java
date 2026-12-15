package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LabTask2 {

	public static void main(String[] args) {

		List<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(3);
		list1.add(5);

		List<Integer> list2 = new ArrayList<>();
		list2.add(2);
		list2.add(4);
		list2.add(6);

		List<Integer> merged = new ArrayList<>();

		for (int i : list1) {
			merged.add(i);
		}
		for (int i : list2) {
			merged.add(i);
		}

		Collections.sort(merged);
		System.out.println(merged);
	}

}
