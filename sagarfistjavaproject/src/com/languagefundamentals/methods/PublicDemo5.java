package com.languagefundamentals.methods;
import java.util.Scanner;

// 3) method with return type + no parameter
//WAP to print the total salary of the employee ..?
public class PublicDemo5 {
	Scanner sc = new Scanner(System.in);

 void main() {
System.out.println("MAIN METHOD STARTED");
 double basic =  basicSalary();
 double hra=hra();
 double lta=lta();
 double sa=specialAlllowance();
 double pf=pf();
 double gr=gratuity();
 System.out.println("total salary :"+(basic+hra+lta+sa+pf+gr));
	}
	private double gratuity() {
	System.out.println("Enter your gratuity");
	double g = sc.nextDouble();
	return (g);
}
	private double pf() {
	System.out.println("Enter Your PF");
	double p = sc.nextDouble();
	return p;
}
	double basicSalary() {
		System.out.println("Enter Your Basic Salary");
		double bs=sc.nextDouble();
		return(bs);
	}
	double hra() {
		System.out.println("Enter Your hra");
		double h= sc.nextDouble();
		return(h);
	}
	double lta() {
		System.out.println("Enter Your lta");
		double l=sc.nextDouble();
		return(l);
	}
	double specialAlllowance() {
		System.out.println("Enter Your specialAlllowance");
		double a=sc.nextDouble();
		return(a);
	}
	double mealAllowance() {
		System.out.println("Enter Your specialAlllowance");
		double m = sc.nextDouble();
		return(m);
	}

}
