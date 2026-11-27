package com.logicalstatements.loops;

import java.util.Scanner;

public class LpDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();
		int rev =reverse(n);
		System.out.println("enter a number :"+rev);
		if(n==rev) {
			System.out.println("the given number is palindrome");
		}else {
			System.out.println("the given number is not a palindrome");
		}
		
		}
	    
		
		public static int reverse(int n) {
		int r=0;
		int reverse=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			reverse=reverse*10+r;}
		return reverse;
	}

}
