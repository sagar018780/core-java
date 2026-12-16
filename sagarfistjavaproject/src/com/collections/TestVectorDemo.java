package com.collections;

import java.util.Enumeration;
import java.util.Vector;

public class TestVectorDemo {

	public static void main(String[] args) {
		Vector<Integer> vn = new Vector<>();
		vn.addElement(10);
		vn.addElement(20);
		vn.addElement(30);
		vn.addElement(40);
		vn.addElement(50);
		vn.addElement(60);

		System.out.println(vn);
//		Iterator<Integer> i = vn.iterator();
//		while (i.hasNext()) {
//			System.out.println(i.next());
//		}
		Enumeration<Integer> en = vn.elements();
		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
	}

}
