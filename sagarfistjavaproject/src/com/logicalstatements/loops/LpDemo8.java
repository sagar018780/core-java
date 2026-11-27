package com.logicalstatements.loops;

import java.util.Scanner;

public class LpDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();//456
		int r = 0;
		int sum = 0;
		while (n > 0) {
			r = n % 10; //6,5,
			n = n / 10; //45,4,0
			sum = sum + r; //6+5+4
		}
		System.out.println("digit sum :" + sum);
	}

}
