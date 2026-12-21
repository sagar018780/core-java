package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Retrieve {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//		Step 1 :
		Class.forName("com.mysql.cj.jdbc.Driver");
//      Step2:
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db", "root", "7075");
//		step3:
		PreparedStatement ps = con.prepareStatement("select * from students");
//		step4:
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getInt(3));
		}

	}

}
