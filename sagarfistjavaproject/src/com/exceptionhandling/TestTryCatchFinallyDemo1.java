package com.exceptionhandling;

import java.util.Scanner;

public class TestTryCatchFinallyDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter a message :");
		String str = sc.nextLine();
		System.out.println(str);
		try 
		{
		    System.out.println("in try");
		    System.out.println(10/2);
		}catch(Exception e) 
		{
			System.out.println("in catch");
			e.getMessage();
		}finally 
		{
			System.out.println("in finally");
			sc.close();
		}

	}

}
