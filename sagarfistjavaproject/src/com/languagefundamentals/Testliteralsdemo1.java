package com.languagefundamentals;

public class Testliteralsdemo1 {
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		int a1 =100;
		int a2 = 200;
		int a3 = 123;
		// DECIMAL LITERALS : base is 10 : 0 - 9 
		
		// WHEN EVER THE NUMBER START WITH 0 WILL CONSIDER AS OCTAL
		// OCTAL LITERALS : BASE : 8 : 0 - 7
		// 0*8^3 +1*8^2 +2*8^1 +3*8^0 = 64+16+3=83
		int a4 = 0123; // 83
		int a5 = 0345; //0*8^3+3*8^2+4*8^1+5*8^0 = 192+32+5  = 229
		int a6 = 0675; // 0*8^3+6*8^2+7*8^1+5*8^0 = 384 +56 +5 =445
		// int a7 =0286; // out of range of octal literals
		
		// WHENEVER THE NUMBER START WITH '0X' WILL CONSIDER AS HEXA - DECIMAL LITERAL
		// BASE : 16 : 0 - 9 : A-F:a-f
		// A/a= 10,B/b=11 ,...,F/f=15
		
		int a7 = 0x123;  //0*16^3+1*16^2+2*16^1+3*16^0 = 256+32+3=291
		int a8 = 0x1a1b; //0*16^4+1*16^3+10*16^2+1*16^1+11*16^0 = 4096+2560+16+11 = 5915
		int a9 = 0xDAD; // 0*16^3+13*16^2+10*16^1+13*16^0 =3328+160+13 =3501
		// int a10 = 0xbEer; // out of range of hexa-decimal;
		
		
		System.out.println(a1); //100
		System.out.println(a2); //200
		System.out.println(a3); //123
		System.out.println(a4); //83
		System.out.println(a5); //229
		System.out.println(a6); //445
		System.out.println(a7); //291
		System.out.println(a8); //6683
		System.out.println(a9); //3501
		
		
		

		
		
	}

}
