package com.languagefundamentals.constructors;

//in java, whenever the program does not contain any other constructors then 
//java compiler will create a default constructor
public class Student {
	int sid;
	String name;

	Student() {
		System.out.println("NO ARG CONSTRUCTOR CALLED");
		sid = 1001;
		name = "UNKNOWN";
	}

	public static void main(String[] args) {
		// the below object created with the help of default constructor
		Student s1 = new Student();
		s1.sid = 18;
		s1.name = "kohli";
		s1.studentInfo();

		Student s2 = new Student();
		s2.studentInfo();
		
		Student s3 = new Student();
		s3.studentInfo();

		System.out.println("MAIN METHOD ENDED");
	}

	void studentInfo() {
		System.out.println("*******************");
		System.out.println("Student ID :" + sid);
		System.out.println("Student Name :" + name);
	}

}
