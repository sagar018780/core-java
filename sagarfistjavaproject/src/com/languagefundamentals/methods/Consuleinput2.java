package com.languagefundamentals.methods;
import java.math.BigDecimal;
import java.util.Scanner;

public class Consuleinput2 {
	static void fullname(String fname,String lname) {
		System.out.println("FULL NAME : "+fname+" "+lname);
	}
	static void age(int a) {
		System.out.println("AGE : "+a);
		
	}
	static void fatherName(String name) {
		System.out.println("FATHER NAME : "+name);
	}
	static void mothername(String name1) {
		System.out.println("MOTHER NAME : "+name1);
	}

	static void salary(BigDecimal sal ) {
		System.out.println("SALARY : "+sal);
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER YOUR FIRST NAME :");
		String fname =sc.nextLine();
		System.out.println("ENTER YOUR LAST NAME :");
		String lname=sc.nextLine();
		System.out.println("ENTER YOUR AGE");
		int a = sc.nextInt();
		System.out.println("ENTER YOUR FATHER NAME");
		sc.nextLine();
		String name =sc.nextLine();
		System.out.println("ENTER YOUR MOTHER NAME");
		String name1=sc.nextLine();
		System.out.println("ENTER YOUR SALARY");
		BigDecimal sal=sc.nextBigDecimal();
		
		
		
		fullname(fname,lname);
		age(a);
		fatherName(name);
		mothername(name1);
		salary(sal);

	}

}
