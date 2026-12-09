package com.oops.polymorphism;

//how interface provides multiple inheritance
interface in1 {
	public void method1();

	public void method2();

	public default void hello() {
		System.out.println("defalut method called from in1");
	}
}

interface in2 {
	void method3();
	public default void hello() {
		System.out.println("defalut method called from in1");
	}

	void method4();
}

interface in3 extends in1, in2 {

	@Override
	default void hello() {
		in1.super.hello();
	}

}

class InImpl implements in3 {

	@Override
	public void method1() {
		System.out.println("method 1 called");

	}

	@Override
	public void method2() {
		System.out.println("method2 called");

	}

	@Override
	public void method3() {
		System.out.println("method 3 called");

	}

	@Override
	public void method4() {
		System.out.println("method 4 called");
		
	}

	

}

public class TestDemo6 {

	public static void main(String[] args) {
		InImpl t1 = new InImpl();
		System.out.println("main method started ");
		t1.method1();
		t1.method2();
		t1.method3();
		t1.hello();

	}

}
