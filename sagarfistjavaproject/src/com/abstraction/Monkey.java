package com.abstraction;

public class Monkey implements Animal {
	
	@Override
	public void run() {
		System.out.println("monkeys can jump and run");
	}

	@Override
	public void sound() {
		System.out.println("grruuu - gruuuu");
	}

	@Override
	public void walk() {
		System.out.println("monkey can walk and runs like anything");

	}

	@Override
	public void eat() {
		System.out.println("monkey eats fruits");
	}

}
