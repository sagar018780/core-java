package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLsDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();
		fizzbuzz(n);

		System.out.println("main method started");
	}

	static void fizzbuzz(int n) {

		for (int i = 1; i <= n; i++) {
			
			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println(i + ": fizz & buzz");
			}
			else if (i % 5 == 0) {
				System.out.println(i + ": fizz ");
			} 
			else if (i % 3 == 0) {
				System.out.println(i + ": buzz");
			} 
			else {
				System.out.println(i);
			}
		}
	}
}
