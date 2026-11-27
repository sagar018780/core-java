package com.logicalstatements.loops;

import java.util.Scanner;

public class LpDemo6 {

	static boolean isprime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i < n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();
		isprime(n);
		int count = 0;

		for (int i = 1; i <= n; i++) {
			if (isprime(i)) {
				count++;
				System.out.println(i + " - " + count);
			}
			
		}
		if (n == count) {
			System.out.println("given number is prime ");
		} else {
			System.out.println("given number is not prime");
		}

	}
}
