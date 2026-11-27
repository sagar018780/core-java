package com.languagefundamentals.methods;

import java.util.Scanner;

public class Practice1 {
	static Scanner sc = new Scanner(System.in);
	
	static String fullname(String fname,String lname) {
		return(fname+" "+lname);
	}

	static int age(int a) {
		return a;
	}
	long phoneno(long phone) {
		return phone;
	}

	public static void main(String[] args) {
		Practice1 p1 = new Practice1();
		System.out.println("MAIN METHOD STARTED :");
		System.out.println("ENTER YOUR FIRSTNAME :");
		String f = sc.nextLine();
		System.out.println("ENTER YOUR LAST NAME ");
		String l = sc.nextLine();
		System.out.println("ENTER YOUR AGE :");
		int a = sc.nextInt();
		sc.nextLine();
		System.out.println("ENTER YOUR QUALIFICATION");
		String q = sc.nextLine();
		System.out.println("ENTER YOUR PHONE NUMBER :");
		long p = sc.nextLong();
		System.out.println("ENTER YOUR SALARY :");
		double s=sc.nextDouble();
		

		String name = fullname(f,l);
		int ag = age(a);
		String qn=qualification(q);
		long pn = p1.phoneno(p);
		double sal=p1.sal(s);
		System.out.println("****DEATAILS****");
		System.out.println("FULL NAME :"+name);
		System.out.println("AGE :" + ag);
		System.out.println("QUALIFICATION :"+qn);
		System.out.println("PHONE NO :"+pn);
		System.out.println("SALARY :"+sal);
		
		

	}

	private static String qualification(String qln) {
		return qln;
		
		
	}
	double sal(double sal) {
		return sal;
	}

}