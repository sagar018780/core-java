package com.abstraction;

public class Cat implements Animal {

	@Override
	public void sound() {
		System.out.println("Meow - Meow");

	}

	@Override
	public void walk() {
		System.out.println("cat Walk");

	}

	@Override
	public void eat() {
		System.out.println("cat eats rats ");

	}

}
