package com.languagefundamentals.constructors;

class Animal1 {
	String name;
	int age;
	
	Animal1(){
		
	}
	public Animal1(String name, int age) {
		System.out.println("para con from animal");
		this.name = name;
		this.age = age;
	}

	public static void main(String[] args) {

	}
}

public class Cat extends Animal1 {

	Cat(String name, int age) {
		super( name,  age);
		System.out.println(" no arg con from cat");
	}
	Cat(Cat c){
		this.name=c.name;
		this.age=c.age;
	}

	public static void main(String[] args) {
		System.out.println("main method started from cat");
		Cat c = new Cat("BABLU",01);
		c.Catinfo();
		
		Cat c1 = new Cat(c);
		c1.Catinfo();
		System.out.println("main method ended from cat");

	}

	void Catinfo() {
		System.out.println("name of the cat :"+name );
		System.out.println("age of the cat :"+age);
	}

}
