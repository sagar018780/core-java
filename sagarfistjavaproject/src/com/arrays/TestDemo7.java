package com.arrays;

import java.util.Arrays;
//write a program to print two array data elements into one 
public class TestDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		int[] a1 = { 1, 2, 3, 4 };
		int[] a2 = { 5, 6, 7, 8 };
		int[] a3 = new int[a1.length + a2.length];

		for (int i = 0; i < a1.length; i++) {
			a3[i] = a1[i];
		}
		System.out.println(Arrays.toString(a3));

		for (int i = 0; i < a2.length; i++) {
			a3[a1.length + i] = a2[i];
		}
		System.out.println(Arrays.toString(a3));

	}

}
