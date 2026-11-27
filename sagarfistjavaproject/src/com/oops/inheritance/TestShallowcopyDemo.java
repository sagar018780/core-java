package com.oops.inheritance;

class Employee implements Cloneable {
	int id;

	@Override
	public String toString() {
		return "employee [id=" + id + ", name=" + name + ", address=" + address + "]";
	}

	public Employee(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	public Employee clone() throws CloneNotSupportedException {
		return (Employee) super.clone();
	}

	String name;
	Address address;
}

class Address {
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}

	@Override
	public String toString() {
		return "Address [city=" + city + "]";
	}
}

public class TestShallowcopyDemo {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address add = new Address("Japan");
		Employee emp = new Employee(5, "sagar", add);

		Employee emp2=emp.clone();
		System.out.println(emp);
		System.out.println("*************");
		System.out.println(emp2);
		System.out.println("*************");
		emp2.id=2;
		emp2.name="luffy";
		emp2.address.city="banglore";
		System.out.println(emp2);
		System.out.println("*************");
		System.out.println(emp);
	}

}
