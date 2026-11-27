package com.oops.encapsulation;

public class TestAccount {

	public static void main(String[] args) {
		Account a = new Account();
		a.setAccno(1234);
		a.setBalance(1000000);
		a.setName("sagar");

		System.out.println("ACC NO :" + a.getAccno());
		System.out.println("NAME :" + a.getName());
		System.out.println("BALANCE :" + a.getBalance());

	}

}
