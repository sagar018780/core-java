package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main metod started");
		System.out.println("enter a number :");
		try {
			int a = sc.nextInt();
			System.out.println("enter b number :");
			int b = sc.nextInt();
			System.out.println(a / b);
		} 
		
		catch (ArithmeticException e) {
			System.err.println("in catch of AE");
			e.printStackTrace();
		}
		catch (InputMismatchException e) {
			System.err.println("in catch of IME");
			e.printStackTrace();
		}
		System.out.println("good morning!");
		System.out.println("have a good day");
		System.out.println("all the best");
	}

}
