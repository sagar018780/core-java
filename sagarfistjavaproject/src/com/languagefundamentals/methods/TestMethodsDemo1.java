package com.languagefundamentals.methods;

//method with no return type and parameters

public class TestMethodsDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		TestMethodsDemo1 t = new TestMethodsDemo1();

		// calling methods
		TestMethodsDemo1.welcome();
		t.hello();

		System.out.println("main method ended");

	}

	public static void welcome() {
		System.out.println("welcome to vcube");
	}

	public void hello() {
		System.out.println("hello ! good morning have a nice day");
	}

}


