package com.abstraction;

public interface Animal {

	public static final String Org_name = "Vcube";

	public abstract void sound();

	public abstract void walk();

	public abstract void eat();

	/// default methods in interface :

	public default void sleep() {
		System.out.println("All animals sleep at night");
		hello();
	}

	public default void run() {
		System.out.println("every animals runs");
	}

	/// static methods in interface
// whenever we want to provide utility constant behavior we use static method
// default methods can not override
// we can access static with interface name not with parent reference variable
	
	public static void breath() {
		System.out.println("animals breath for survival");
		hello();
	}

	/// private methods :
//to avoid duplicate functionalities in static and default methods
//private method we can not override
//scope: can access with in class only
	
	static private void hello() {
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
	}

	public static void main(String[] args) {
		hello();
	}
}
