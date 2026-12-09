package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TestDemo10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		int[] numbers = new int[5];
		System.out.println("enter numbers :");
		
		for(int i=0;i<numbers.length;i++) {
             numbers[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(numbers));
		for(int a=numbers.length-1;a>=0;a--) {
			System.out.print(numbers[a]+" ");
		}
	}

}
