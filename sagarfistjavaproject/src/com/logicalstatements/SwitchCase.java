package com.logicalstatements;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter jersey number :");
		int jersey = sc.nextInt();
		switch (jersey) {
		case 18: {
			System.out.println("VK: virat kohli");
			System.out.println("chase master !! king ");
		}
			break;
		case 7: {
			System.out.println("MSD: mahendra singh dhoni");
			System.out.println("cool captain !!");

		}
			break;
		case 48: {
			System.out.println("RS: rohit sharma");
			System.out.println("stylish batsman of India");
		}
			break;
		}

	}

}
