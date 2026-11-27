package com.oops.polymorphism;

public class TestMOLDemo3 {

	public static void main(String[] args) {
		TestMOLDemo3 t3 = new TestMOLDemo3();
		t3.info(null);
		t3.info("sagar");

	}

//	String welcome(String s) {
//		return s;
//	same method name with same parameter datatype: compile time error
//
//	}
//	void Welcome(String s) {
//		System.out.println( s);
//	}

	void info(String s) {
		System.out.println("String arg method callled");
	}

	void info(Object o) {
		System.out.println("object arg method called");
	}

//	The method info(String) is ambiguous for the type TestMOLDemo3
//	void info(Integer i) {
//		System.out.println("wrapper data type integer arg method called");
//	}

}
