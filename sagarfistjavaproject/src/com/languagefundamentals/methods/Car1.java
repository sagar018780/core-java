package com.languagefundamentals.methods;

public class Car1 {
	String brand;
	String model;
	double price;
	String colour;
	int year;

	Car1() {
		this("unknown"); // calling 1 arg con in no arg
	}

	// 1arg
	Car1(String brand) {
		System.out.println("one arg constructor called");
		this(brand, "unkonwn"); // calling 2 arg in 1 arg
	}

	// 2arg
	Car1(String brand, String model) {
		System.out.println("two arg con called");
		this(brand,model,133);
	}

//3arg
	Car1(String brand, String model, double price) {
		System.out.println("3arg con called");
		this(brand,model,price,"unknown");
	}

//4arg
	Car1(String brand, String model, double price, String colour) {
		System.out.println("4arg con called");
		this(brand,model,price,colour,2020);
			}

//5 arg
	Car1(String brand, String model, double price, String colour, int year) {
		System.out.println("5arg con called");
		this.brand = brand;
		this.model = model;
		this.price = price;
		this.colour = colour;
		this.year = year;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("welcome to vcube car show-room");
		Car1 c1 = new Car1();
		c1.carinfo();
		Car1 c2 = new Car1("sonet");
		c2.carinfo();
		
	
	}

	void carinfo() {
		System.out.println("**********************");
		System.out.println("CAR BRAND :" + brand);
		System.out.println("CAR model :" + model);
		System.out.println("CAR price :" + price);
		System.out.println("CAR colour :" + colour);
		System.out.println("CAR year :" + year);

	}

}
