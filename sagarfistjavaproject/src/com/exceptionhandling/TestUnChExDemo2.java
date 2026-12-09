package com.exceptionhandling;

public class TestUnChExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		try {
			System.out.println("in try");
//			System.out.println(10 / 0);
//			System.out.println(10.5/0); //infinity
//			System.out.println(10.5/0.0); //infinity
//			System.out.println(10/0.0);  //infinity
			System.out.println(0.0 / 0.0); // NaN

		} catch (Exception e) {
			System.err.println("in catch");
//			System.err.println(e.getMessage()); //description
//			System.err.println(e.toString()); //name+description
//			System.err.println(e); //name+description
//			e.printStackTrace(); // name+description+location

		}

	}

}
