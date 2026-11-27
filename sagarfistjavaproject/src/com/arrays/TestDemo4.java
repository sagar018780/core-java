package com.arrays;

//WAP to print minimum value and maximum value
public class TestDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 7, 3, 5, 9, 2, 8, 23, 65, 24, 78, 1, 14 };
		int min = arr[0];
		int max = arr[0];

//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] < min) {
//				min = arr[i];
//			}
//		}
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] > max) {
//				max = arr[i];
//			}
//		}
		for (int n : arr) {
			if (min > n) {
				min = n;
			} else if (max < n) {
				max = n;
			}
		}
		System.out.println(min);
		System.out.println(max);

	}

}
