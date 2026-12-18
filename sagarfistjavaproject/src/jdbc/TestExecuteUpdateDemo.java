package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestExecuteUpdateDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//		try {
///		Step 1: Load the Driver Class
//		 Unhandled exception type ClassNotFoundException
		Class.forName("com.mysql.cj.jdbc.Driver");

///		Step2 : Connection
//			Unhandled exception type SQLException
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db", "root", "7075");

///		Step3:Create Statement Object

//			Unhandled exception type SQLException
		Statement st = con.createStatement();
		int n = st.executeUpdate("insert into students values (3,'babblu',100);");
		if (n > 0) {
			System.out.println(n + "row(s) inserted");
		} else {
			System.out.println("something went wrong");
		}
		
//		st.executeLargeUpdate("create table customer(cid int primary key,cname varchar (40));");
//		     System.out.println("customer table created");

		///			Step 4: close
//			Unhandled exception type SQLException
		st.close();
//		} catch (Exception e) {
//			System.out.println(e);
//		}

	}

}
