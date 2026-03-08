package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class JDBC_Connectivity {

	public static void main(String[] args) {
		
		try {
			// Step 1 : register the driver...
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Step 2 : Establish connection..
			
			String url="jdbc:mysql://localhost:3306/college";
			String username="root";
			String password="ramBp123@";
			Connection con=DriverManager.getConnection(url,username,password);
			
			// Step 3 : create statemnts...
			
			Statement stmt = con.createStatement();
			
			// Stp 4 : Execute Statement...
			
//			boolean b = stmt.execute("create table program2(s_id int , s_name varchar(20));");
//			System.out.println(b);
			
			//step 5 : close all connections...
			
			// insert values..
			
			int rows = stmt.executeUpdate("insert into program2(s_id,s_name) values (1,'ram'),(2,'Hari'),(3,'Babu'),(4,'Raju');");
			System.out.println(rows +"rows updated...");
			stmt.executeQuery("select * from program2");
			con.close();
			
			}catch(Exception e) {
				
			System.out.println(e);
		}
		

	}

}
