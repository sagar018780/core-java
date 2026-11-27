package com.logicalstatements.loops;

import java.util.Scanner;

//#WAP TO PRINT FACTORS/DIVISORS OF A NUMBER

public class LsDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter a number :");
		int n = sc.nextInt();
		findFactor(n);
		System.out.println("main method ended");

	}
	static void findFactor(int n){
	for (int i = 1; i <= n / 2; i++)
		if(n %i==0) 
		System.out.print(+i + " ");
	System.out.println(n);}

}
