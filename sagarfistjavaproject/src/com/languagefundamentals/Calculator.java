package com.languagefundamentals;

public class Calculator {
	
	
 
	void add(int a,int b){
		System.out.println("addition : "+ (a+b));

	 };
	 
	 void subtract(int a,int b){
		 System.out.println("substraction : "+(a-b));
		 
	 };
	 void multiply(int a,int b) {
		 System.out.println("multipication : "+(a*b));
	 }
	  void divide(int a,int b){
		  System.out.println("divide : "+ (a/b));
		  
	  };
  
	 ;
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add(9,3);
		c.subtract(10,5);
		c.multiply(10,10);
		c.divide(6,3);

	}

}
