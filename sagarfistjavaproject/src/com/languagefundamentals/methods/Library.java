package com.languagefundamentals.methods;

import java.util.Scanner;

public class Library {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("ENTER TITLE");
		String t=sc.nextLine();
		System.out.println("ENTER NO OF FICTION BOOKS :");
		int fb=sc.nextInt();
		System.out.println("ENTER NO OF DRAMA BOOKS :");
		int db=sc.nextInt();
		System.out.println("ENTER NO OF SCIENCE BOOKS :");
		int sb=sc.nextInt();
		System.out.println("ENTER NO OF LATE DAYS");
		double ld=sc.nextDouble();
		System.out.println("ENTER FINE PER DAY");
		double fd=sc.nextDouble();
		System.out.println("ENTER NO OF BOOKS");
		double nb=sc.nextDouble();
		System.out.println("1-FICTION");
		System.out.println("2-DRAMA");
		System.out.println("3-SCIENCE");
		System.out.println("ENTER TYPE NO");
		double c=sc.nextDouble();
		
		
		String a1=getBookTitle(t);
		int b1=calculateTotalBooks(fb,db,sb);
		double c1=calculateFine(ld,fd);
		boolean d1=checkBookAvailability(nb);
		char e1=getBookCategory(c);
		System.out.println("BOOT TITLE :"+a1);
		System.out.println("TOTAL BOOKS :"+b1);
		System.out.println("FINE :"+c1);
		System.out.println("AVAILABILITY :"+d1);
		System.out.println("TYPE :"+e1);
	
	}

	static String getBookTitle(String title) {
		return title;
	}

	static int calculateTotalBooks(int fiction, int drama, int science) {
		return (fiction + drama + science);
	}

	static double calculateFine(double latedays, double fineperday) {
		return (latedays * fineperday);
	}

	static boolean checkBookAvailability(double bavailability) {
		return (bavailability > 0);
	}

	static char getBookCategory(double category) {
		if (category == 1)
			return 'F';
		else if (category == 2)
			return 'D';
		else if (category == 3)
			return 'S';
		else
			return 'O';

	}
}
