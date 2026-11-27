package com.logicalstatements;

import java.io.InputStream;
import java.util.Scanner;

public class LSage {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter your age:");
		int age = sc.nextInt();
		if(age<0) {
			System.out.println("invalid age");
		}
		else if (age > 60) {
			System.out.println("old age");
		} else if (age >= 40) {
			System.out.println("middle age");
		} else if (age >= 19) {
			System.out.println("young age");
		}
		else if(age>=10) {
			System.out.println("teen age");
		}
		else if(age>=5) {
			System.out.println("childern");
		}
		else if(age>=0) {
			System.out.println("kid");
		}

	}

}
