package com.arrays;

import java.util.Scanner;
//wap to check whether given number is from array?
public class TestDemo8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		int[] numbers = { 1, 2, 3, 4, 6, 7, 11, 4, 2, 43, 53, -13, -80, -24 };
		System.out.println("enter a number :");
		int key = sc.nextInt();

		boolean status = false;
//		for (int n : numbers) {
////			if (n == key) {
////				status = true;
////				System.out.println("given number from array!!");
////				break;
////			}
			for(int i=0;i<numbers.length;i++) {
				if(i==key) {
					status = true;
					System.out.println("the given number is from array");
					break;}
				}
				if(!status) {
					System.out.println("not from array");
				}
				
			
			
		}

	}


