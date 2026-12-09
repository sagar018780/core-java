package com.exceptionhandling;

import java.util.Scanner;

public class TestThrowDemo1 {

	public static void main(String[] args) throws SagarException {
		System.out.println("main method started");
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("enter your age :");
			int a = sc.nextInt();

			if (a > 18) {
				System.out.println("elligible for voting and license");
			} else {
				throw new SagarException("fuck off ");
			}
		}
		System.out.println("main method ended");

	}

}
