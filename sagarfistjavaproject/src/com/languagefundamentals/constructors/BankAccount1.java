package com.languagefundamentals.constructors;

public class BankAccount1 {
	long accountNumber;
	String accountHolderName;
	double balance;
	String branch;

	BankAccount1(long accountNumber, String accountHolderName, double balance, String branch) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.branch = branch;
	}

	public BankAccount1(BankAccount1 b) {
		this.accountNumber = b.accountNumber;
		this.accountHolderName = b.accountHolderName;
		this.balance = 12234567;
		this.branch = "muthojipet";
	}

	public static void main(String[] args) {
		BankAccount1 b = new BankAccount1(3652454789L, "raja", 1000000, "narsampet");
		b.displayAccountdetails();
		BankAccount1 b1 = new BankAccount1(b);
		b1.displayAccountdetails();
	}

	void displayAccountdetails() {
		System.out.println("*******************************");
		System.out.println("ACCOUNT NUMBER :" + accountNumber);
		System.out.println("ACCOUNT HOLDER NAME :" + accountHolderName);
		System.out.println("BALANCE :" + balance);
		System.out.println("BRANCH :" + branch);
	}

}
