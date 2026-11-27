package com.languagefundamentals.methods;

import java.util.Scanner;

public class Car {
static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("ENTER CAR MODEL");
		String cm=sc.nextLine();
		System.out.println("ENTER SPEED");
		int s=sc.nextInt();
		System.out.println("ENTER TIME");
		int t=sc.nextInt();
		System.out.println("ENTER DISTANCE");
		double ds=sc.nextDouble();
		System.out.println("ENTER MILEAGE");
		double M=sc.nextDouble();
		System.out.println("ENTER FUEL AVAILABLE ");
		double fa=sc.nextDouble();
		System.out.println("FUEL REQUIRED");
		double fr=sc.nextDouble();
		System.out.println("1-SUV");
		System.out.println("2-HATHER");
		System.out.println("3-SUV");
		System.out.println("ENTER CAR TYPE");
		int ct=sc.nextInt();
		
		
		String car=getCarModel(cm);
		int d=calculateDistance(s,t);
		double f=fuelCost(ds,M);
		boolean cfs=CheckWhetherFuelIsSufficient(fa,fr);
		char c=carType(ct);
		System.out.println("CAR MODEL :"+car);
		System.out.println("DISTANCE :"+d);
		System.out.println("FUEL COST :"+f);
		System.out.println("is Fuel Sufficient :"+cfs);
		System.out.println("CAR TYPE :"+c);
	}
	static String getCarModel(String carmodel) {
		return carmodel;
	}
	static int calculateDistance(int speed,int time) {
		int distance=speed*time;
		return(distance);
	}
	static double fuelCost(double distance,double mileage) {
		double fuelused=distance/mileage;
		double fuelcost=fuelused*100;
		return(fuelcost);
	}
	static boolean CheckWhetherFuelIsSufficient(double availableFuel,double requiredfuel) {
		return(availableFuel>=requiredfuel);
	}
	static char carType(int type) {
		if(type==1)
			return'S';
		else if(type==2)
			return'H';
		else if(type==3)
			return'S';
		else
			return'S';
					
	}

}
