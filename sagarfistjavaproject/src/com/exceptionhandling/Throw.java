package com.exceptionhandling;

import java.util.Scanner;

public class Throw {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int a = sc.nextInt();
		System.out.println("enter b number :");
		int b = sc.nextInt();
		System.out.println(a/b);
		if(b!=0) 
		{System.out.println(a/b);}
		else 
		{ throw new ArithmeticException("no no");}
		System.out.println("main method ended");

	}

}
