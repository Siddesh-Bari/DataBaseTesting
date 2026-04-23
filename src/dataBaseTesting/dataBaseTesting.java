package dataBaseTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class dataBaseTesting {

	public static void main(String[] args) throws SQLException {
		
		String URL="jdbc:mysql://localhost:3306/college";
		String username="root";
		String password="Pass123";
		
		Connection con=DriverManager.getConnection(URL, username, password);
		
		Statement stmt=con.createStatement();
		
		ResultSet rs=stmt.executeQuery("select * from college;");
		
		while(rs.next())
		{
			int id=rs.getInt(1);
			String fname=rs.getString(2);
			int age=rs.getInt(3);
			
			System.out.println(id+"||"+fname+"||"+age);
		}
		

	}

}
