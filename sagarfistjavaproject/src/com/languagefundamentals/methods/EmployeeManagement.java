package com.languagefundamentals.methods;

import java.util.Scanner;

public class EmployeeManagement {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");
		System.out.println("ENTER YOUR FIRST NAME :");
		String f = sc.nextLine();
		System.out.println("ENTER YOUR LAST NAME :");
		String l = sc.nextLine();
		System.out.println("ENTER YOUR MONTH SAL");
		int AS= sc.nextInt();
		sc.nextLine();
		System.out.println("ENTER YRS OF EXPERIENCE");
		char y = (char) sc.nextInt();
		
		
		
		
       //calling methods
		String name =getEmployeeName(f,l);
		int Asal =annualSalary(AS);
		boolean cb=checkElligibiltyForBonus((double)AS);
		double bonus =bonus((double)AS);
		char EL =getEmployeeLevel(y);
		
		System.out.println("FULL NAME :"+name);
		System.out.println("EMPLOYEE LEVEL :"+EL);
		System.out.println("ANNUAL SAL :"+Asal);
		System.out.println("BONUS :"+bonus);
		System.out.println("ELLIGIBILITY FOR BONUS :"+cb);
		System.out.println("EMPLOYEE LEVEL :"+EL);
		
	}
	static String getEmployeeName(String fname,String lname) {
		return(fname+" "+lname);
	}
	static int annualSalary(int sal) {
		return sal *12;
	}
	static double bonus(double salary ) {
		return(salary*0.10);
	}
	static boolean checkElligibiltyForBonus( double sal) {
		return  sal>=30000;
	}
	static char getEmployeeLevel(double experience) {
		 if (experience>=5)
			 return 's';
		 else if(experience>=3)
			 return 'H';
		 else if (experience>=1)
			 return'F';
		 else
			 return'T';
	}
	

}
