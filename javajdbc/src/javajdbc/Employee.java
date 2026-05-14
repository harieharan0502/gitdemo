package javajdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Employee {

	public static void main(String[] args) {
		
	
			
			String url="jdbc:mysql://localhost:3306/emp";
		    String user="root";
		    String password="root";

 try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection(url,user,password);
	Statement stmt=con.createStatement();
	ResultSet rs=	stmt.executeQuery("Select *from empdetails");
	
	
	rs.next();
	System.out.println("id :"+rs.getInt(1) + " Name :"+rs.getString(2)+" Age :"+rs.getInt(3));;
	
 } catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
 }


	}

}
