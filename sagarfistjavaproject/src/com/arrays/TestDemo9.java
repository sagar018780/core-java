package com.arrays;

import java.util.Scanner;

// WAP to find occurrence of given number
public class TestDemo9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] numbers = { 1, 3, 4, 2, 42, 3, 3, 3, 2, 3, 4, 2, 5, 4, 2, 4, };
		System.out.println("enter a number :");
		int key = sc.nextInt();
		int count = 0;
		for (int i = 0; i < numbers.length; i++) {

			if (numbers[i] == key) {
				count++;
			}

		}
		System.out.println("count of given number is :" + count);

	}

}
