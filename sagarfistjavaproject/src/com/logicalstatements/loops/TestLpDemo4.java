package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLpDemo4 {
//7 X 1 = 7
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a table you want to print :");
		int n = sc.nextInt();
		System.out.println("enter how many times you want");
		int n1 = sc.nextInt();

		for (int i = 1; i <= n1; i++) {
			System.out.println(n + " " + "X " + i + "= " + n * i);
		}

		System.out.println("main method ended");
	}

}
