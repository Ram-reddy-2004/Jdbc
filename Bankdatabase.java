package jdbc;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
public class Bankdatabase {

	public static void main(String[] args) throws Exception{
		Scanner s= new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/college";
		String username="root";
		String password="ramBp123@";
		
		Connection con= DriverManager.getConnection(url,username,password);
		Statement stmt=con.createStatement();
		//stmt.execute("create table Bank(emp_name varchar(20),emp_p varchar(10),balance decimal(10,2));");
		
//		System.out.print("Enter no of records : ");
//		int n=s.nextInt();
//		s.nextLine();
//		for(int i=0;i<n;i++) {
//			System.out.print("Enter name : ");
//			String name=s.nextLine();
//			System.out.print("Enter password : ");
//			String pass = s.nextLine();
//			System.out.print("Enter balance : ");
//			double salary = s.nextDouble();
//			s.nextLine();
//			
//			stmt.executeUpdate("insert into Bank values('"+name+"','"+pass+"',"+salary+");");
//			
//			
//		}
		String na=s.nextLine();
		String pa=s.nextLine();
		ResultSet rs=stmt.executeQuery("select * from Bank where emp_name='"+na+"' and emp_p = '"+pa+"';");
		
		System.out.println();
		if(rs.next()) {
			//System.out.println("name\t\tpassword\tsalary");
			//while(rs.next()) {
//				String name=rs.getString("emp_name");
//				String pass=rs.getString("emp_p");
				double sal=rs.getDouble("balance");
				System.out.println("Bank Balance = "+sal);
				
			}
		//}
		else {
			System.out.println("Login in failed..");
		}
		

	}

}
