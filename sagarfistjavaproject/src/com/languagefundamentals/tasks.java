package com.languagefundamentals;

public class tasks {
	int usermoney = 100;
	int pencilcost=7;
	int pencils = usermoney/pencilcost;
	int remainingbalance = usermoney%pencilcost;
	
	public static void main(String[]args) {
		tasks t1 = new tasks();
		System.out.println("pencils : "+t1.pencils);
		System.out.println("remainingbalance : "+t1.remainingbalance);
	}

	

}
