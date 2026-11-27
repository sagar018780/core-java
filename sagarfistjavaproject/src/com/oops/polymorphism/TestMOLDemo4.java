package com.oops.polymorphism;

import java.util.Scanner;

//WAP to print area of triangle circle 
public class TestMOLDemo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TestMOLDemo4 t4 = new TestMOLDemo4();

		System.out.println("main method started");
		System.out.println("enter base value :");
		int base = sc.nextInt();

		System.out.println("enter height value :");
		int height = sc.nextInt();

		System.out.println("Area of Triangle :");
		t4.findArea(base, height);

		System.out.println("enter radius of circle");
		int radius = sc.nextInt();
		System.out.println("Area of Circle :");
		t4.findArea(radius);

	}

	void findArea(int base, int height) {
		System.out.println(0.5 * base * height);

	}

	double findArea(int r) {
		return Math.PI * r * r;

	}

}
