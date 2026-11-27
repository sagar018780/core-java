package com.languagefundamentals.methods;

import java.util.Scanner;

public class ProductManagement {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");
		System.out.println("ENTER NAME OF MOBILE");
		String n=sc.nextLine();
		System.out.println("ENTER NAME OF LAPTOP");
		String n1=sc.nextLine();
		System.out.println("ENTER NAME OF BUDS");
		String n2=sc.nextLine();
		System.out.println("ENTER QUANTITY OF MOBILE");
		int q1 = sc.nextInt();
		System.out.println("ENTER QUANTITY OF LAPTOP");
		int q2 = sc.nextInt();
		System.out.println("ENTER QUANTITY OF BUDS");
		int q3 = sc.nextInt();
		System.out.println("ENTER PRICE OF PRODUCT");
		double p= sc.nextDouble();
		System.out.println("ENTER DISCOUNT  PERCENTAGE");
		double dp= sc.nextDouble();
		System.out.println("1 - Mobile");
        System.out.println("2 - Laptop");
        System.out.println("3 - Buds");

        System.out.print("Enter Category Number: ");
        int PCategory = sc.nextInt();

		
		String na=ProductNames(n,n1,n2);
		int qn=calculateQuantity(q1,q2,q3);
		double finalp=Calculatefinalpricewithdiscount(p,dp);
		boolean cpa=Checkproductavailability(qn);
		char Pcategory=getProductCategory(PCategory);
		System.out.println("PRODCUT NAMES :"+na);
		System.out.println("TOTAL QUANTITY :"+qn);
		System.out.println("FINAL PRICE AFTER DISCOUNT :"+finalp);
		System.out.println("PRODUCT AVAILABILITY :"+cpa);
		System.out.println("PRODUCT CATEGORY :"+Pcategory);
	}

	static String ProductNames(String mobile,String buds,String laptop) {
		return mobile+" "+buds+" "+laptop;
	}
	static int calculateQuantity(int mquantity,int bquantity,int lquantity) {
	  return(mquantity+bquantity+lquantity);
	}
	static double Calculatefinalpricewithdiscount(double price,double discountpercentage) {
		double discount=(price*discountpercentage)/100;
		return(price-discount);
	}
	static boolean Checkproductavailability(int quant) {
		return  quant>0;
	}
	static char getProductCategory(int category) {
		if(category==1)
			return'M';
		else if(category==2)
			return'L';
		else if(category==3)
			return'B';
		else 
			return'0';
	}
}
