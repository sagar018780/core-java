package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class LabTask {

	public static void main(String[] args) {
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(2);
		c1.add(3);
		c1.add(4);
		c1.add(5);
		c1.add(6);
		c1.add(7);
		c1.add(7);
		c1.add(7);
		c1.add(7);
		c1.add(8);
		int evencount = 0;
		int oddcount = 0;
//         System.out.println(c1);
		Iterator<Integer> itr = c1.iterator();

		while (itr.hasNext()) {
			// System.out.println(itr.next());
			int x = itr.next();
			if(x%2==0) {
				evencount++;
			}else {
				oddcount++;
			}	
		}
//		for (int i : c1) {
//			if (i % 2 == 0) {
//				evencount++;
//			} else {
//				if (i % 2 != 0) {
//					oddcount++;
//				} else {
//
//				}
//			}
//		}
		System.out.println("Count of even number :" + evencount);
		System.out.println("Count of odd number :" + oddcount);
	}

}
