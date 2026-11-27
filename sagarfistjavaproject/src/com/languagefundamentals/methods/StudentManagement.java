package com.languagefundamentals.methods;

import java.util.Scanner;

public class StudentManagement {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");
		System.out.println("ENTER YOUR FIRST NAME :");
		String f =sc.nextLine();
		System.out.println("ENTER YOUR LAST NAME :");
		String l =sc.nextLine();
		System.out.println("ENTER MARKS OF TELUGU");
		int t=sc.nextInt();
		System.out.println("ENTER MARKS OF HINDI");
		int h=sc.nextInt();
		System.out.println("ENTER MARKS OF ENGLISH");
		int e=sc.nextInt();
		
		
		
		//CALLING METHODS
		String name =getFullName(f,l);
		int total =CalculateTotalMarks(t,h,e);
		double percentage=calculatePercentage(total,3);
		boolean PF=checkPassFail((int)percentage);
		char gr=getGrade((int)percentage);
		System.out.println("FULL NAME :"+name);
		System.out.println("TOTAL MARKS :"+total);
		System.out.println("PERCENTAGE :"+percentage);
		System.out.println("PASS :"+PF);
		System.out.println("GRADE :"+gr);
	}
	static String getFullName(String firstname,String lastname) {
		return(firstname+" "+lastname);
	}
	static int CalculateTotalMarks(int telugu,int hindi,int english) {
		return(telugu+hindi+english);
	}
	static double calculatePercentage(double totalMarks,double totalsubjects) {
		return(totalMarks/totalsubjects);
	}
	static boolean checkPassFail(int marks) {
		return marks >=50;
	}
	static char getGrade(int marks) {
		if(marks>=90) 
			return 'A';
		else if(marks>=80)
			return'B';
		else if(marks>=70)
			return'C';
		else if(marks>=60)
			return'D';
		else if (marks>=50)
			return'e';
		else
		return'F';
	}

}
