package com.languagefundamentals;
class Address{
	String flat="LIG123";
	String plot="567";
	String city ="hyderabad";
	String street="kphb";
}


public class Employee {
	int  eid = 101;
	String ename = "sagar";
	Address Address = new Address();


	public static void main(String[] args) {
		
	Employee emp1 = new Employee();
		System.out.println(emp1.eid);
		System.out.println(emp1.ename);
		System.out.println(emp1.Address); // Address of the object
		System.out.println(emp1.Address.flat);
		System.out.println(emp1.Address.plot);
		System.out.println(emp1.Address.city);
		System.out.println(emp1.Address.street);
	}	

}
