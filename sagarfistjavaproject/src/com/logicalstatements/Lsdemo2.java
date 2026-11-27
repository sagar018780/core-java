package com.logicalstatements;

import java.util.Scanner;

public class Lsdemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String yn = "";
		do {
			System.out.println("enter a value :");
			int a = sc.nextInt();
			System.out.println("enter b value :");
			int b = sc.nextInt();
			System.out.println("enter symbol like : + - * / %");
			char c = sc.next().charAt(0);
			int result = 0;
			switch (c) {
			case '+' -> result = a + b;
			case '-' -> result = a - b;
			case '*' -> result = a * b;
			case '/' -> result = a / b;
			case '%' -> result = a % b;
			default -> System.out.println("invalid symbol");
			}
			System.out.println("calulated value :" + result);
			System.out.println("do you want to continue ..? enter 'y' for yes'n'for no");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));
		
		System.out.println("calculation closed");
	}
}
