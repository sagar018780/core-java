package com.languagefundamentals.constructors;

public class Vehicle {
	String type;

	Vehicle(String type) {
		this.type = type;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Electric_car e = new Electric_car("ev", "tata", 100000, "120w");
		e.display();

	}

}

class Car extends Vehicle {
	String brand;
	double price;

	Car(String type, String brand, double price) {
		super(type);
		this.brand = brand;
		this.price = price;
	}

}

class Electric_car extends Car {
	String batterycapacity;

	Electric_car(String type, String brand, double price, String batterycapacity) {
		super(type, brand, price);
		this.batterycapacity = batterycapacity;
	}

	void display() {
		System.out.println("type :" + type);
		System.out.println("brand :" + brand);
		System.out.println("price :" + price);
		System.out.println("battery capacity :" + batterycapacity);
	}

}
