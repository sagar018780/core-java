package com.languagefundamentals.methods;
import java.util.Scanner;

public class BABBULbams {
	
	static void m5(float sal) {
		System.out.println("SALARY : "+sal);
	}
	static void m4(String name) {
		System.out.println("FATHER NAME : "+name);
		m5(17000.5F);
	}
	
	static void m3(String name) {
		System.out.println("MOTHERNAME : "+name);
		m4("RAVI");
	}
	
	static void age(int a) {
		System.out.println("AGE : "+a);
		m3("RAJITHA");
		
	}
	
	static void fullname(String name1 ) {
		System.out.println("FULL NAME :"+name1);
			
			if ( name1.equals("BABBUL")) {
		age(21);
		}
		else {System.out.println("details not found");}
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER YOUR FULL NAME");
	    String name1=sc.nextLine();
		
		
		fullname( name1);
	}

}
