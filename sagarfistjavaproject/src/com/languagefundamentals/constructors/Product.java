package com.languagefundamentals.constructors;

public class Product {
	int productId;
	String productName;
	double price;
	int quantity;

	Product(int productId, String productName, double price, int quantity) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;

	}
	 Product(Product product1) {
		this.productId = product1.productId;
		this.productName = product1.productName;
		this.price = product1.price;
		this.quantity = 3;
	}
	
	public static void main(String[] args) {

		Product product1 = new Product(18, "PS5", 80000, 2);
		product1.calculateTotal();
		Product Product2 = new Product(product1);
		Product2.calculateTotal();
	}

	void calculateTotal() {
		System.out.println("******************************");
		System.out.println("PRODUCT 1 NAME :" + productName);
		System.out.println("PRODUCT 1 PRICE :" + price);
		System.out.println("PRODUCT 1 QUANTITY :" + quantity);
		System.out.println("TOTAL PRICE OF THE PRODUCT 1 :" + price * quantity);
	}

}
