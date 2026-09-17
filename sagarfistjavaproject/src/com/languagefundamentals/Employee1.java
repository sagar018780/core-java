package com.languagefundamentals;

public class Employee1 {
	
	int empID ;
	String empName ;
	Long salary ;
	
		 void display() {
			 
		System.out.println("empID : "+ empID);
		System.out.println("empname : "+empName);
		System.out.println("empsalary : "+salary);
		
	};
	
	public static void main(String[] args) {
		
		
		Employee1 s1 = new Employee1();
		    s1.empID=01;
			s1.empName="sagar";
			s1.salary = (long)10000;
		 Employee1 s2 = new Employee1();
		 s2.empID=02;
			s2.empName="babbul";
			s2.salary = (long)20000;
		 Employee1 s3 = new Employee1();
		 s3.empID=03;
			s3.empName="yolo";
			s3.salary = (long)30000;
		s1.display();
		s2.display();
		s3.display();
		
		
		
	}

}
