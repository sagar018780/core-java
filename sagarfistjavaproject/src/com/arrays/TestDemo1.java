package com.arrays;

import java.util.Arrays;

public class TestDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");

//		array declaration
		int[] number;
		long[] phNumbers;
		String[] names[];

//		 array creation
		number = new int[5];
		phNumbers = new long[3];

//	   array initialization
		number[0] = 1000;
		number[1] = 2000;
		number[2] = 3000;
//	 **********************
		phNumbers[0] = 7075030338L;

//	   Accessing the array

		for (int num : number) {
			System.out.println(num);
		}
		System.out.println(Arrays.toString(number));

	}

}
