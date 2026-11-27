package com.languagefundamentals.methods;

import java.util.Scanner;

public class Inputconsole2 {
	static Scanner sc = new Scanner(System.in);
	

	
	
	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("ENTER YOUR FIRSTNAME");
		String f = sc.nextLine();
		System.out.println("ENTER YOUR LAST NAME");
		String l = sc.nextLine();
		System.out.println("ENTER YOUR AGE");
		int a = sc.nextInt();
		
		
		
		fullname( f, l);
		age(a);
	
		
	}
	public static void fullname(String firstname,String lastname){
		 System.out.println("FULLNAME : "+firstname+" "+lastname);}
	public static void age(int a) {
		System.out.println("AGE : "+a);
				
	}
	 

		 
	}


