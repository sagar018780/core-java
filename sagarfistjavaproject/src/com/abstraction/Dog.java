package com.abstraction;

public class Dog implements Animal{
	@Override
	public void sleep(){
		System.out.println("Dogs won't sleep at night");
	}

	@Override
	public void sound() {
		System.out.println("bow - bow");
	}

	@Override
	public void walk() {
		System.out.println("dogs can wak and run like anything");
		
	}

	@Override
	public void eat() {
		System.out.println("dogs can eat anything");
		
	}
	

}
