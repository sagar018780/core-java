package com.exceptionhandling;

public class TestUnChExDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			int[] arr = new int[4];
			arr[0] = 10;
			arr[1] = 10;
			arr[2] = 10;
			arr[3] = 10;
			arr[4] = 10;
			arr[5] = 10;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println("Catch in AIOE ");
			System.err.println(e.getMessage());
		}
//		for (int a : arr) {
//			System.out.println(a);
//		}
		System.out.println("main method ended");
	}
}
