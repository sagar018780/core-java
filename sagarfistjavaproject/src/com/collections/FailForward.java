package com.collections;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailForward {

	public static void main(String[] args) {
		List<Integer> num = new CopyOnWriteArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);

		Iterator<Integer> itr = num.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			num.add(100);
		}
		System.out.println(num);

		for (int i : num) {
			System.out.println(i);
			num.add(100);
		}
		System.out.println(num);

		/// Infinite loop
//		for(int i=0;i<num.size();i++) {
//			System.out.println(num.get(i));
//			num.add(100);
//		}
	}

}
