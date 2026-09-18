package com.languagefundamentals.methods;

public class BankAccount {
	static int balance =1000;

	public static void main(String[] args) {
	
		System.out.println("main method started");
	
		deposit(500);
		withdraw(300);
		System.out.println("main method ended");
	
		
	}
	static void deposit(int amount) {
		balance=balance+amount;
		System.out.println("deposied amount :"+amount);
		System.out.println("final balance : "+balance);
	}
	static void withdraw(int amount) {
		balance=balance-amount;
		System.out.println("withrawed amount :"+amount);
		System.out.println("final balance : "+balance);
	}
	
}
