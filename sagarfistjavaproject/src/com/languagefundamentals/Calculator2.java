package com.languagefundamentals;

public class Calculator2 {
	
	public static void div(int mult,int c) {
		
		int divi = mult/c;
		System.out.println("division : "+divi);
	}
	
	
	public static void mul(int sum,int a) {
		int mult=sum*a;
		System.out.println("multiplication : "+mult);
		div(mult,10);
		
		
		
	}
	
	public static void sub(int sum,int a) {
		int sub = sum-a;
		System.out.println("substraction : "+sub);
		mul(sub, 30);
	}
	
	
	public static void add(int a,int b) {
	 int sum =a+b;
	 System.out.println("addition : "+sum);
	 sub(sum,20);
	 
	}

	public static void main(String[] args) {
		
		add(10,20);
		
	}

}
