package com.languagefundamentals;

public class Student3 {

	static String collegename="vaagdevi";
	
	//local + primitive 
	static void hello() {
		int x =100;
		System.out.println("x value :"+x);
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
	    hello();
	    //local+object variable
		String collegename="vss";
       	//local variable with var keyword	
		var a=10;
		var name="kohli";
		System.out.println(collegename);
		System.out.println(a);
		System.out.println(name);
		System.out.println(Student3.collegename);

	}

}
