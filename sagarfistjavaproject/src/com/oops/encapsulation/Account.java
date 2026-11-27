package com.oops.encapsulation;

public class Account {
	long acc_no;
	double balance;
	String name;

	public static void main(String[] args) {

	}

	public void setAccno(long acc_no) {
		this.acc_no = acc_no;
	}

	public void setBalance(double balance) {
		if (balance > 0) {
			this.balance = balance;
		} else {
			System.out.println("invalid amount");
		}
	}

	public void setName(String name) {
		this.name = name + "~Onepiece Bank";
	}

	public long getAccno() {
		return acc_no;
	}

	public String getName() {
		return name;
	}

	public double getBalance() {
		return balance;
	}

}
