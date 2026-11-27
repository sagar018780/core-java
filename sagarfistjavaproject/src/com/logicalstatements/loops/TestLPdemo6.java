package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLPdemo6 {
	    static void printEven(int n) {
	        if (n < 2) {
	            return;
	        }

	        printEven(n - 2);
	        System.out.println(n);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the limit: ");
	        int n = sc.nextInt();

	        if (n % 2 != 0) {
	            n--;
	        }

	        printEven(n);
	    }
	}
