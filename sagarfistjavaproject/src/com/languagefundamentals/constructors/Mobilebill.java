package com.languagefundamentals.constructors;

import java.util.Scanner;

public class Mobilebill {
	double price;
	int quantity;
	double deliverycharge;
	double mobilecost;
	double finalbill;
	
	Mobilebill(){
		this(0);
	}
	Mobilebill(double price){
		this( price,0);
	}
	Mobilebill(double price,int quantity){
		this(price,quantity,0);
	}
	Mobilebill(double price,int quantity,double deliverycharge){
		this.price=price;
		this.quantity=quantity;
		this.deliverycharge=deliverycharge;
		mobilecost = price*quantity;
		finalbill=mobilecost+deliverycharge;
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter mobile price :");
		double price= sc.nextDouble();
		System.out.println("enter quantity");
		int quantity = sc.nextInt();
		System.out.println("enter deliverycharge");
		double deliverycharge = sc.nextInt();
	
		
		Mobilebill m = new Mobilebill(price,quantity,deliverycharge);
		System.out.println("model :");
		System.out.println("price  :"+m.price);
		System.out.println("quantity :"+m.quantity);
		System.out.println("mobilecost :"+m.mobilecost);	
		System.out.println("deliverycharge  :"+m.deliverycharge);
		System.out.println("final bill :"+ m.finalbill);
	}
	
	
	
}
