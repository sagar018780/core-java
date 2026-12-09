package com.exceptionhandling;

public class SomeUnchEx {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;

//		ArithmeticException 
		try {
			System.out.println(a / b);
		} catch (ArithmeticException e) {
			System.out.println(e.toString());
		}
//		System.out.println("ArithmeticException completed");

//		ArrayIndexOutOfBoundsException
		int[] arr = { 10, 20, 30, 40, 50 };
		try {
			System.out.println(arr[6]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.toString());
		}
//		System.out.println("ArrayIndexoutOfBoundsException completed");

//		NullPointerException
		String str = null;
		try {
			System.out.println(str.length());
		} catch (NullPointerException e) {
			System.out.println(e.toString());
		}

//		StringOutOfBoundsException 
		String name = "sagar";
		try {
			System.out.println(name.charAt(6));
		} catch (IndexOutOfBoundsException e) {
			System.out.println(e.toString());
		}
//		NumberFormatException
		try {
			String convert = "123ABC";
			Integer.parseInt(convert);
		} catch (NumberFormatException e) {
			System.out.println(e.toString());
		}
	}

}
