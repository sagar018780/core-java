package com.arrays;
import java.util.Arrays;
import java.util.Scanner;
//console based creation of an array
public class TestDemo5 {
	
	static boolean isPrime(int d) {
		boolean status=true;
		if(d==0||d==1) {
			return false;
		}
		for(int i=2;i<d;i++) {
			if(d%i==0) {
				status=false;
				break;
			}
		}
		
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");

		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int[] digit = new int[size];

		System.out.println("enter the values");
		for (int i = 0; i < size; i++) {
			digit[i] = sc.nextInt();
		}
//		System.out.println(Arrays.toString(digit)); 
		for (int d : digit) {
			if(isPrime(d)) {
			System.out.println(d);}
		}
	}

}
