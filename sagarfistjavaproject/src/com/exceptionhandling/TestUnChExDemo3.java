package com.exceptionhandling;

public class TestUnChExDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String s1 = "sagar";
		System.out.println(s1.length()); // 5
		String s2 = "kohli";
		System.out.println(s2.length()); // 5

		try {
			String s3 = null;
			System.out.println(s3.length());
		} catch (NullPointerException e) {
			System.out.println("in catch");
//			System.err.println(e.getMessage());
			System.err.println(e.toString());
		}
	}

}
