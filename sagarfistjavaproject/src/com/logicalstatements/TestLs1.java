package com.logicalstatements;

import java.util.Scanner;

public class TestLs1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");

		System.out.println("enter your age :");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("Good day!!");
			System.out.println("your are elligible for voting and driving license");
		} else {
			System.out.println("not elligible");
			System.out.println("thank you");
		}
	}

}
