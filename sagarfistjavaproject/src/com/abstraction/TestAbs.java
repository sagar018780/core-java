package com.abstraction;

public abstract class TestAbs implements TestIn {
	
//	abstract method
	public abstract void method7() ;
		
//	concrete method
	public void method6() {
		System.out.println("concrete method called from TestAbs");
	}

//	No-Arg constructor
	TestAbs(){
		System.out.println("No-arg Constructor Called from TestAbs");
	}
	@Override
	public void method1() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method3() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method4() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method5() {
		// TODO Auto-generated method stub
		
	}

	

}
