package com.abstraction;

public class Test1 extends TestAbs {
   
	public void method1() {
		System.out.println("method 1 called from Test1");
	}
	public void method2() {
		System.out.println("method 2 called from Test1");
	}
	@Override
	public void method7() {
		System.out.println("abstract method called from Test1");
		
	}
   
}
