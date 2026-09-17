package com.languagefundamentals;

public class Product {
	int productId;
	String productName;
	double Price;
	int quantity;

	void calculator(double Price ,int quantiy) {
		double Total =Price*quantity;
		System.out.println("productId : "+productId);
		System.out.println("productName : "+productName);
		System.out.println("Price : "+Price);
		System.out.println("quantity : "+quantity);
		System.out.println("total :" + Total);
	}
	
  
	public static void main(String[] args) {
		Product p = new Product();
		p.productId=1;
		p.productName="tv";
		p.Price=1000;
		p.quantity=10;
		Product p1 = new Product();
		p1.productId=2;
		p1.productName="phone";
		p1.Price=2000;
		p1.quantity=20;
		Product p2 = new Product();
		p2.productId=3;
		p2.productName="car";
		p2.Price=100000;
		p2.quantity=2;
		
		
		
		p.calculator(1000,10);
	
		p1.calculator(2000,20);

		p2.calculator(100000,2);
	
	}

}
