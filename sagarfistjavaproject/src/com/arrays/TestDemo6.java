package com.arrays;

import java.util.Arrays;
import java.util.Scanner;
//write program to print whose name starts with s and ends r
public class TestDemo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main mthod started");
		String arr[] = new String[5];
		System.out.println("Enter names :");
         
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextLine();
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i].toLowerCase().startsWith("s")&&arr[i].endsWith("r")) {
				System.out.println(arr[i]);
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
