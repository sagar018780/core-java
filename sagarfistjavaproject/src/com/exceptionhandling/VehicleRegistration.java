package com.exceptionhandling;

import java.util.Scanner;

public class VehicleRegistration {
	static int customerAge;
	static String licenseNumber = "";
	static boolean isDriveTestQualified;
	static double amount;

	public static void main(String[] args)
			throws AgeException, LicenseException, DriveTestException, TestAmountException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age :");
		customerAge = sc.nextInt();
		sc.nextLine();
		if (customerAge > 18) {
			System.out.println("Enter LicenseNumber :");
			licenseNumber = sc.nextLine();
			int len = licenseNumber.length();
			if (len >= 8) {
				System.out.println("is your drive test qualified :");
				isDriveTestQualified = sc.nextBoolean();
				if (isDriveTestQualified == true) {
					System.out.println("enter amount :");
					amount = sc.nextDouble();
					if (amount > 1500) {
						System.out.println("Registration successful");
					} else {
						throw new TestAmountException("InvalidAmount");
					}
				} else {
					throw new DriveTestException("Driving Test Not Qualified Exception");
				}
			} else {
				throw new LicenseException("InvalidLicenseNumberException");
			}
		} else {
			throw new AgeException("Invalid Age For Licence Exception");
		}

	}

}
