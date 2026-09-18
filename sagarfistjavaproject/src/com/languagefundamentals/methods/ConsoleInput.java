package com.languagefundamentals.methods;
import java.util.Scanner;

public class ConsoleInput {
	public static void firstName(String fname,String lname) {
		System.out.println("fullName : " +fname+" "+lname);
	}
    public static void age(int a) {
    	System.out.println("age : "+a);
    }
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter your first name : ");
		String fname =sc.nextLine();
		System.out.println("enter your lastname");
		String lname =sc.nextLine();
		System.out.println("enter your age");
		int a =sc.nextInt();
		
		
		
		
		
		
		
		
		firstName( fname ,lname);
		age(a);
		
		

	}

}
