package com.abstraction;

public class DriverAnimal {

	public static void main(String[] args) {

		System.out.println("welcome to animal park");

		Animal cat = new Cat();
		Animal dog = new Dog();
		Animal monkey = new Monkey();

		System.out.println("****cat******");
		cat.eat();
		cat.sound();
		cat.walk();
		cat.sleep();
		cat.run();
		Animal.breath();
		
		System.out.println("****dog******");
		dog.eat();
		dog.sound();
		dog.walk();
		dog.sleep();
		dog.run();
		Animal.breath();

		System.out.println("****monkey******");
		monkey.eat();
		monkey.sound();
		monkey.walk();
		monkey.sleep();
		monkey.run();
		Animal.breath();
	}

}
