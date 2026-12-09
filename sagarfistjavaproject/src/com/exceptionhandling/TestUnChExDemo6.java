package com.exceptionhandling;

import java.util.Scanner;

public class TestUnChExDemo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started ");
		System.out.println("enter a number :");
		try {
			int n1 = sc.nextInt();
			System.out.println("enter a another number :");
			int n2 = sc.nextInt();
			int n3 = n1 / n2;
			String str1 = "The one-piece is real";
			System.out.println(str1.charAt(n3));
		} catch (StringIndexOutOfBoundsException e) {
			System.err.println("Catch in SIOOE");
			System.err.println(e.getMessage());
		} catch (ArithmeticException e) {
			System.err.println("Catch in AE");
			System.err.println(e.getMessage());
		}
		System.out.println("main method ended ");
		System.out.println("hello ");

	}

}
