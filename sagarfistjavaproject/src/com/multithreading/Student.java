package com.multithreading;

class Student3 extends Thread {
	@Override
	public void run() {
		System.out.println("Name : shanks");
		System.out.println("Attendence Percentage : 90%");
	}
}

class Student2 extends Thread {

	@Override
	public void run() {
		System.out.println("Name : subbu");
		System.out.println("Attendence Percentage : 100%");
	}
}

public class Student extends Thread {

	public static void main(String[] args) {
		Student s1 = new Student();
		Student2 s2 = new Student2();
		Student3 s3 = new Student3();
		s1.start();
		s2.start();
		s3.start();

	}

	@Override
	public void run() {
		System.out.println("Name : Sagar");
		System.out.println("Attendence Percentage :30%");
	}

}
