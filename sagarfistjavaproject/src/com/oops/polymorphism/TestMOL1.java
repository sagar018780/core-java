package com.oops.polymorphism;

//byte -int-float -double(auto promotion)
//char can not convert into byte int float double
public class TestMOL1 {

	public static void main(String[] args) {
		TestMOL1 t1 = new TestMOL1();
		System.out.println("main method started");
		t1.add();
		t1.add(10);
		t1.add(50L);
		t1.add(599f);
		t1.add(234567.98);
		t1.add('A');

	}

	void add() {
		System.out.println("No-arg method called");
	}

	void add(int a) {
		System.out.println("one-arg int method called ");
	}

	void add(long l) {
		System.out.println("one-arg long method called ");
	}

	void add(float f) {
		System.out.println("one-arg float method called");
	}

	void add(double d) {
		System.out.println("one-arg double method called");
	}

	void add(char c) {
		System.out.println("one-arg method char called");
	}
//	char can convert into int but not to double float long...

}
