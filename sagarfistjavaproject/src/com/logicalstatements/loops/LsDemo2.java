package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to find the given number is perfect or not 
public class LsDemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("main method started ");
		System.out.println("enter a number :");

		int n = sc.nextInt();

		boolean status = isperfect(n);

		if (status) {
			System.out.println("the given number is perfect");

		} else {
			System.out.println("the given number is not perfect");
		}

		System.out.println("main method ended ");
	}

	static boolean isperfect(int n) {

		boolean status = false;

		int sum = 0;

		for (int i = 1; i <= n / 2; i++) {

			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			status = true;
		}

		return status;
	}
}
