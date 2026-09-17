package com.languagefundamentals;

public class Bankaccount {
	int accoutnumber;
    String holdername;
    double balance;
    
    void deposite(double amount) {
    	System.out.println("balance : "+balance);
    	balance = balance +amount;
    	System.out.println("deposited : "+amount);
    	System.out.println("updated balance : "+ balance);
    };
    
    void withdraw(double amount) {
    	if(amount<=balance) {
    		balance = balance-amount;
    		System.out.println("withdrawed : "+amount);
    		System.out.println("updated balance : "+ balance);
    	}
    	else{
    		System.out.println("Insufficient balance");
    	};
    };
    void displaybalance() {
    	System.out.println("account number : " +accoutnumber);
    	System.out.println("balance : "+balance);
    };
	

	public static void main(String[] args) {
		Bankaccount b = new Bankaccount();
		b.accoutnumber=23456;
		b.holdername = "sagar";
		b.balance = 10000;
		b.deposite(2000);
		b.withdraw(13000);
		b.displaybalance();
	}

}
