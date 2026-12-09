package com.exceptionhandling;

import java.util.Scanner;

public class TestUnChExDemo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter a number :");
		int a = sc.nextInt();
		System.out.println("enter another number :");
		int b = sc.nextInt();
		String str = "sagar";

		try {
			System.out.println("in try");
			System.out.println(a / b);
			System.out.println(str.length());

		} catch (ArithmeticException | NullPointerException e) {
			System.err.println("Catch in AE or NE");
		}
//		  catch (ArithmeticException e) {
//			System.err.println("Catch in AE");
//		} catch (NullPointerException e) {
//			System.err.println("Catch in NE");
//		}
	}

}
