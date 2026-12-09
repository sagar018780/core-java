package com.exceptionhandling;

public class TestUnChExDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		TestB t1 = new TestB();
		TestA t2 = new TestA();
		TestA t3 = new TestB();
		TestB t4 = (TestB) new TestA();
	}

}

class TestA {

}

class TestB extends TestA {

}
