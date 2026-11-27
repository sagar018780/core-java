package com.logicalstatements;

import java.util.Scanner;

public class LsJob {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter your name :");
		String name = sc.nextLine();
		System.out.println("nice to meet you mr." + name);
		System.out.println("enter your age :");
		int age = sc.nextInt();
		if (age >= 21) {
			System.out.println("your ellible,complete further process !!");
			System.out.println("enter your branch :");
			sc.nextLine();
			String branch = sc.nextLine();
			if (branch.equals("datascience") || branch.equals("computerscience")) {
				System.out.println("good to go, continue !!");
				System.out.println("enter your cgpa");
				float cgpa = sc.nextFloat();
				if (cgpa >= 8) {
					System.out.println("your cgpa is good !!");
					System.out.println("enter your height and weight");
					float height = sc.nextFloat();
					int weight = sc.nextInt();
					if ((height >= 5.3 && height <= 6.0) && (weight >= 60 && weight <= 80)) {
						System.out.println("nice lesso go");
						System.out.println("do you smoke :");
						boolean dsboolean = sc.nextBoolean();
						if (!dsboolean) {
							System.out.println("we are good !!to go");
						} else {
							System.out.println("you can leave");
						}
					} else {
						System.out.println("go to gym");
					}

				} else {
					System.out.println("improve ur cgpa!!");
				}
			} else {
				System.out.println("your branch is not elligible, to our profile");
			}

		} else {
			System.out.println("sorry !!your age is not matching our description");
		}

	}

}
