package com.languagefundamentals;

public class student1 {
	
	//object+static variables
	static String collegename="vss";
	
	//primitive+static variables
	static int collegeid=12;
	
	//int +instance variables
	int roll_number;
	
	//String +instance variables
	String name;
	
	
	

	public static void main(String[] args) {
		student1 s =new student1();
		final int a;
		a=2;
		System.out.println(a);
		
		
		System.out.println("main method started");
        System.out.println("accessing the static data with in the class");
        System.out.println(collegename);
        System.out.println(collegeid);
        
        System.out.println("accessing the static data using the class name");
        System.out.println(student1.collegename);
        System.out.println(student1.collegeid);
        
        //The static field student1.collegename should be accessed in a static way
        System.out.println("accessing the static data using the reference variable");
        System.out.println(s.collegename);
        System.out.println(s.collegeid);
        
        student1 s1 =null;
        System.out.println(s1.collegeid);
        System.out.println(s1.collegename);
        
        student1 s2 =new student1();
        s2.roll_number=123;
        s2.name ="sagar";
        System.out.println(s2.roll_number);
        System.out.println(s2.name);
        
	}
}



