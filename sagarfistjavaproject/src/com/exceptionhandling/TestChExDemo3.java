package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//connecting from java program to DB to display table Row's info 
public class TestChExDemo3 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("main method started");

		/// step1: load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class loaded successfully");

		/// step2: Establish the connection object info
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db", "root", "7075");

		/// step3: Create The Statement Object
		Statement st = con.createStatement();

		/// step 4:Create the ResultSet to Display Table info
		String sql = "select * from emp;";
		ResultSet rs = st.executeQuery(sql);
		while (rs.next()) {
			System.out.print(rs.getInt(1) + " ");
			System.out.print(rs.getString(2) + " ");
			System.out.print(rs.getString(3) + " ");
			System.out.print(rs.getInt(4) + " ");
			System.out.print(rs.getDate(5) + " ");
			System.out.print(rs.getInt(6) + " ");
			System.out.print(rs.getInt(7) + " ");
			System.out.println(rs.getInt(8) + " ");
			System.out.println("____________________________________________");
		}

	}

}
