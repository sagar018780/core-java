package com.logicalstatements.loops;

import java.util.Scanner;

public class LpDemo3 {
// WAP to print factorial of given number using for loop
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");

		int n = sc.nextInt();

		factorial(n);

		System.out.println("main method ended");

	}

	static void factorial(int n) {
		int fact = 1;
		for (int i = n; i >= 1; i--) {
			fact = fact * i;
		}
		System.out.println("the factorial of number :" + fact);
	}

}
