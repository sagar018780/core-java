package com.languagefundamentals.methods;

class Student {
	int sid;
	String sname;

}

class employee {
	int empid;
	double esal;
	String empname;
}
class doctor{
	int did;
	String dname;
}

public class Testinfo {

	public static Student getStudent() {
		Student s = new Student();
		s.sid = 10;
		s.sname = "sagar";
		return s;
	}

	public static employee getemployee() {
		employee emp = new employee();
		emp.empid = 12;
		emp.esal=12345;
		emp.empname = "ranjith";
		return emp;

	}
	public static doctor getdoctor() {
		doctor doc = new doctor();
		doc.did=123;
		doc.dname="sga";
		return doc;
	}

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");

		Student st = getStudent();
		System.out.println(st.sid);
		System.out.println(st.sname);
		
		employee e = getemployee();
		System.out.println(e.empid);
		System.out.println(e.empname);
		doctor d =  getdoctor();
		System.out.println(d.did);
		System.out.println(d.dname);
		

		System.out.println("MAIN METHOD ENDED");

	}

}
