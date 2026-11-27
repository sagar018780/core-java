package operstors;

import java.util.Scanner;

public class arthematicTestDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int a = sc.nextInt();
		System.out.println("enter b number");
		int b = sc.nextInt();

		System.out.println("addition of two numbers :" + (a + b));
		System.out.println("substraction of two numbers :" + (a - b));
		System.out.println("multiplication of two numbers :" + a * b);
		System.out.println("division of two numbers :" + a / b);
		System.out.println("moduls of two numbers :" + a % b);

	}

}
