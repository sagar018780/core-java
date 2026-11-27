package com.arrays;

public class TestDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { 10, 20, 2, 5, 60 };

//     System.out.println(arr[0]);
//     System.out.println(arr[4]);

		for (int a : arr) {
			if (a > 20) {
				System.out.println(a);
			}
		}

	}

}
