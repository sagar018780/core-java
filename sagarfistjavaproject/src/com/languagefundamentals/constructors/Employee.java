package com.languagefundamentals.constructors;

public class Employee {
	String name;
	int id;
	long sal;
	Employee(String name,int id,double sal){
		this.name = name;
		this.id=id;
		this.sal=(long) sal;
	}

	public static void main(String[] args) {
		Employee emp = new Employee("sagar",18,10000000);
		System.out.println("name :"+emp.name);
		System.out.println("Id :"+emp.id);
		System.out.println("sal :"+emp.sal);
		
	}

}
