package com.languagefundamentals;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

class Dog{
	
}
class cat{
	
}
public class Testdatatypesdemo2 {
	/// String is a collection of characters store it into a single variable with double quotes.
	/// string literals
	 String str ="JACk";
	 String str1 = new String(); //String object
	 String str2 = new String("sagar"); //String object
	 
	 // the below object is created with the help
	 // default constructor provided by java compiler
	 // whenever your class does not contain any constructor then only
	 // java compiler will create a default constructor
	 // Testdatatypesdemo2 t = new Testdatatypesdemo2();
	 
	   /// CE : type MissMatch: cannot convert from int to BigInteger
	   /// BigInteger bi1= 100; CE
	   /// CE : the constructor BigInteger () is undefined
	    // BigInteger bi2 = new BigInteger();
	 // translates the decimal string Representation of a BigInteger to BigInteger
	  BigInteger bi1= new BigInteger("74709409709409578570856598");
	  BigInteger bi2=new BigInteger("74709409709409578570856598");
	  
	  BigDecimal bd;
	//converting Primitive data type values to wrapper object data types will consider as
	// auto-boxing
	  Integer in = 100;  // int ..> Integer ..> Auto-boxing
	// internally it works with ValueOf()  method Integer class.
	// Integer in = integer.valueOf(100);
	  
	 // converting wrapper object data type to primitive data type will consider as 
	 // auto-unboxing
	  int a = in;
	  // internally it works with intValue() or byteValue()
	  // int a1 = in.intValue();
	  
	  // / the constructor Integer(String) is deprecated since version 9
	  Integer i2 = new Integer("2147483647") ;
	  
	  Float f;
	  Character ch;
	  Boolean boo;
	  
	  Dog d;
	  cat c;
	  
	public static void main(String[] args) {
		System.out.println("main method started");
		Testdatatypesdemo2 t1 = new Testdatatypesdemo2();
		
		System.out.println(t1.str1);
		System.out.println(t1.str2 + "-Vcube"); //+concatenation
		
		//  the operator + is undefined for the argument type(s)
		//  java.math.Biginteger,java.math.Biginteger
		//  System.out.println(t1.bi1+t1.bi2);
		System.out.println(t1.bi1.add(t1.bi2));
		System.out.println(t1.bi1.multiply(t1.bi2));
		System.out.println(t1.bi1.divide(t1.bi2));
		
		System.out.println(t1.str1);//null
		System.out.println(t1.bi1);//0 null
		System.out.println(t1.bd);//0 null
		
		System.out.println(t1.in);//0
		System.out.println(t1.f);//0.0
		System.out.println(t1.ch);//
		System.out.println(t1.boo);
		
		System.out.println(t1.d);
		System.out.println(t1.c);

		System.out.println("main method ended");

		
		
		
		
		
	}
	
}
