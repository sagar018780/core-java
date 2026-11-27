package com.languagefundamentals.methods;

import java.util.Scanner;

public class BankAccount1 {
	static Scanner sc = new Scanner(System.in);
	static int balance =1000;

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");
		System.out.println("ENTER YOUR FIRST NAME");
		String f = sc.nextLine();
		System.out.println("ENTER YOUR LAST NAME");
		String l = sc.nextLine();
		System.out.println("ENTER DEPOSITE MONEY");
		int d= sc.nextInt();
		System.out.println("ENTER PRINCAL AMOUNT");
		double p=sc.nextDouble();
		System.out.println("ENTER RATE OF INTREST");
		double r=sc.nextDouble();
		System.out.println("ENTER TIME PERIOD");
		double t=sc.nextDouble();

		String name=getAccountHolderName(f, l);
		int depo=Calculatebalanceafterdeposit(d);
		double intr=calculateIntrest(p,r,t);
		boolean cheb=checkSufficientBalance(balance);
		char type=getAccountType(balance);
		System.out.println("FULLNAME :"+name);
		System.out.println("BALANCE AFTER DEPOSITE :"+depo);
		System.out.println("INTREST :"+intr);
		System.out.println("SUFFIECIENT BALANCE :"+cheb);
		System.out.println("ACC TYPE :");
		
	}
		

	static String getAccountHolderName(String fname, String lname) {
		return (fname + " " + lname);
	}

	static int Calculatebalanceafterdeposit(int deposited) {

		return(balance+deposited);
	}
	static double calculateIntrest(double principal,double rate,double time) {
		return(principal*rate*time)/100;
	}
	static boolean checkSufficientBalance( int balance) {
		return balance>0;
	}
	static char getAccountType(double balance) {
		if(balance<=50000)
			return'A';
		else if (balance<=40000)
			return'B';
		else if (balance<=30000)
			return'C';
		else if (balance<=20000)
			return'D';
		else if (balance<=10000)
			return'E';
		else if (balance<=5000)
			return'F';
		else 
		return'G';
	}
}
