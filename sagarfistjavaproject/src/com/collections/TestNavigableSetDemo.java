package com.collections;


import java.util.HashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class TestNavigableSetDemo {

	public static void main(String[] args) {
		NavigableSet<Integer> ns = new TreeSet<>();
		ns.add(1000);
		ns.add(4000);
		ns.add(1500);
		ns.add(2000);
		ns.add(2500);
		ns.add(3000);
		ns.add(3500);
		ns.add(4000);
       

//       Returns the least element in this set greater than or equals to given or
//		returns null if there is no such element
		System.out.println(ns.ceiling(1000)); // 1000
		System.out.println(ns.ceiling(1200)); // 1500
		System.out.println(ns.add(4100)); // true
		System.out.println(ns.ceiling(4200)); // null
		System.out.println(ns);

//      Returns the greatest element in this set less than or equals to given or
//		returns null if there is no such element
		System.out.println(ns.floor(1200)); // 1000
		System.out.println(ns.floor(2300)); // 2000
		System.out.println(ns.floor(1000)); // null

//		higer():
//		returns the the least element in this set Strictly greater than the given element 
//		returns null if there is no such element
		System.out.println(ns.higher(3200)); //3500
		System.out.println(ns.higher(2600)); //3000
		System.out.println(ns.higher(1600));  //2000
		System.out.println(ns.higher(4000)); //4100
		
//		lower():
//		returns the greatest element in this set strictly less than given or 
//		null is there is no such element
		System.out.println(ns.lower(2500)); //2000
		System.out.println(ns.lower(1254));  //1000
		System.out.println(ns.lower(2451));  //2000
		System.out.println(ns.lower(3412));   //3000
		
		Set<Integer> ns1 = new HashSet<>();
		ns1.add(1000);
		ns1.add(4000);
		ns1.add(1500);
		ns1.add(2000);
		ns1.add(2500);
		ns1.add(3000);
		ns1.add(3500);
		ns1.add(4000);
		ns1.add(null);
		ns1.add(null);
		System.out.println(ns1);
		
	}

}
