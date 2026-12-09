package com.exceptionhandling;

import java.util.Scanner;

public class HospitalPortal {

	public static void main(String[] args) throws InvalidPatientIdException, ReasonException, AmountException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Hospital Portal");
		System.out.println("enter your Patient Id :");
		int pid = sc.nextInt();

		if (pid != 0) {
			System.out.println("Enter reason for sickness :");
			sc.next();
			String rs = sc.nextLine();
			if (rs != null) {
				System.out.println("enter your amount :");
				int a = sc.nextInt();
				if (a != 0) {
					System.out.println("your appointment is successfully scheduled");
				} else {
					throw new AmountException("Invalid Amount!!");
				}
			} else {
				throw new ReasonException("Invalid reason!!");
			}
		} else {
			throw new InvalidPatientIdException("InvalidPatientIdException");
		}
		
		
		
		System.out.println("ended");

	}

}
