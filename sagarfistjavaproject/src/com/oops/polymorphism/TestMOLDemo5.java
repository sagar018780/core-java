package com.oops.polymorphism;

public class TestMOLDemo5 {

	public static void main(String[] args) {
		TestMOLDemo5 t5 = new TestMOLDemo5();
		System.out.println("main method started");
		t5.add(98,58,48,24);
		t5.add(98,58,48,24,34,7664,324);
		t5.add(98,58,48,24,65);
		t5.add(98,58,48,24);
		t5.add(98,58,48);
		t5.add(98,58);
		

	}
	void add(int...a) {
		System.out.println("method called");
	}

}
