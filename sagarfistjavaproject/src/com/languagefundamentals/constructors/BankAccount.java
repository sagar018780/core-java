package com.languagefundamentals.constructors;

public class BankAccount {
	int accountNumber;
	String customerName;
	String accountType;
	double balance;

	BankAccount(int accountNumber, String customerName, String accountType, double balance) {
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.accountType = accountType;
		this.balance = balance;

	}

	void display() {
		System.out.println("AC :" + accountNumber);
		System.out.println("CUSTOMER NAME :" + customerName);
		System.out.println("ACC TYPE :" + accountType);
		System.out.println("BALANCE :" + balance);
	}

	public static void main(String[] args) {
		System.out.println("**********CUSTOMER 01************");
		BankAccount b1 = new BankAccount(2345, "SAGAR", "SAVINGS", 50000);
		b1.display();
		System.out.println("*********CUSTOMER 02*************");
		BankAccount b2 = new BankAccount(7654, "BABLU", "SAVINGS", 10000);
		b2.display();

	}

}
