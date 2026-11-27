package com.languagefundamentals.constructors;
class Animal{
	String breed;
	int age;
	
	public static void main(String[] args) {
		System.out.println("main method started from animal");
	}
	Animal(){
		System.out.println("no arg constructor from animal");
	}
	Animal(String breed,int age){
		this.breed=breed;
		this.age=age;
		System.out.println("para con called from animal");
	}
}

public class Dog extends Animal {
	
	Dog(String breed,int age){
		super(breed,age);
		
	}
	Dog(){
		super("husky",4);
		System.out.println("no arg con from dog");
	}
	public static void main(String[] args) {
		System.out.println("main method from dog");
		Dog d2 = new Dog("poberian",10);
		d2.doginfo();
		
		Dog d1 = new Dog("german shepard",5);
		d1.doginfo();
		
		Dog d = new Dog();
		d.doginfo();
		System.out.println("main method ended");
		
	}
	void doginfo() {
		System.out.println("**********************");
		System.out.println("breed of dog :"+breed);
		System.out.println("age of dog :"+age);
	}
}
