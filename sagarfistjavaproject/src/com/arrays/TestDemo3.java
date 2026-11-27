package com.arrays;

public class TestDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] marks = { 99, 98, 97, 96, 95, 94 };
		int sum = 0;
		int avg = 0;

//		for (int i = 0; i < marks.length; i++) {
//			sum += marks[i];
//		}
		for(int m:marks) {
			sum+=m;
		}
		avg = sum / marks.length;

		System.out.println("sum :"+sum);
		System.out.println("avg :"+avg);
	}

}
