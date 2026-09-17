package com.languagefundamentals;

public class Employee2 {
	int empId;
	String empName;
	double empsalary;
	
	
	 
	 
	Employee2(int empId,String empName,double empsalary){
		this.empId=empId;
		this.empName=empName;
		this.empsalary =empsalary;
	}
	void display() {
		 System.out.println("empid : "+empId);
		 System.out.println("empname : "+empName);
		 System.out.println("empsalary : "+empsalary);
	}
	
	public static void main(String[] args) {
		Employee2 e = new Employee2(1,"sagar",11000); 	
		Employee2 e1 = new Employee2(2,"yoyo",12000); 	
		Employee2 e2 = new Employee2(3,"babbul",15000); 	
		e.display();
		e1.display();
		e2.display();
		
		
	}

}
