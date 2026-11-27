package com.oops.polymorphism;

public class TestMOLDemo2 {

	public static void main(String[] args) {
		TestMOLDemo2 t2 = new TestMOLDemo2();
		t2.addition(40, 60);
		t2.addition(90, 100);
		t2.addition(5.3f, 6.4f);
	}

	void addition(int a, int b) {
		System.out.println("two int args addition method called");
	}

	void addition(int a, float b) {
		System.out.println("one int, one float args method called");
	}

	void addition(float a, int b) {
		System.out.println("one float , one int args method called");
	}

	void addition(float a, float b) {
		System.out.println("float,float args method called");
	}

}
