package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//		Step 1 :
		Class.forName("com.mysql.cj.jdbc.Driver");
//      Step2:
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db", "root", "7075");
//		step3:
		PreparedStatement ps = con.prepareStatement("insert into students values(?,?,?)");
		ps.setInt(1, 4);
		ps.setString(2, "shanks");
		ps.setInt(3, 100);

		int n = ps.executeUpdate();
		if (n > 0) {
			System.out.println(n + " row(s) inserted");
		} else {
			System.out.println("Something went wrong!");
		}
	}

}
