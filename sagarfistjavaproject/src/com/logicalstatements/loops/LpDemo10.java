package com.logicalstatements.loops;

import java.util.Scanner;

public class LpDemo10 {

	
	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("enter a number :");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean flag = isarmstrong(n);
		
		if(flag) {
			System.out.println("given number is arm strong");
		}else {
			System.out.println("given number is not arm strong");
		}

	}

	static boolean isarmstrong(int n) {
		boolean status = false;
		int r = 0;
		int temP = n;
		int sumP = 0;

		String str = Integer.toString(n);
		int digitcount = str.length();

		while (n > 0) {
			r = n % 10;
			n = n / 10;
			sumP = (int) (sumP + Math.pow(r, digitcount));
		}
		if (sumP == temP) {
			status=true;
		}

		return status;
	}

}
