package com.languagefundamentals;

public class Student2 {
	long rollNo;
	String studentName;
	int marks;
	
	void displaydetails() {
		System.out.println("roll no : "+rollNo);
		System.out.println("student Name : "+studentName);
		System.out.println("marks : "+marks);
		
	};
	
	void checkresult() {
		if(marks>=40) {System.out.println("pass");}
		else {System.out.println("fail");}
		
	};
	public static void main(String[] args) {
		Student2 s = new Student2();
		s.rollNo= (long)(18);
		s.studentName= "sagar";
		s.marks=50;
		Student2 s1 = new Student2();
		s1.rollNo= (long)(19);
		s1.studentName= "babbul";
		s1.marks=30;
		Student2 s2= new Student2();
		s2.rollNo= (long)(20);
		s2.studentName= "yolo";
		s2.marks=80;
		s.displaydetails();
		s.checkresult();
		s1.displaydetails();
		s1.checkresult();
		s2.displaydetails();
		s2.checkresult();
		
	}

}
