package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.ResultSet;
public class Prepared_Statemets {

	public static void main(String[] args) throws Exception{
		Scanner s = new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/college";
		String username="root";
		String password="ramBp123@";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement stmt= con.prepareStatement("insert into Bank values(?,?,?);");
		System.out.print("Enter name : ");
		String name=s.nextLine();
		System.out.print("Enter password : ");
		String pass=s.nextLine();
		System.out.print("Enter salary : ");
		Double sal=s.nextDouble();
		stmt.setString(1, name);
		stmt.setString(2, pass);
		stmt.setDouble(3, sal);
		stmt.executeUpdate();
//		if(rs.next()) {
//			System.out.println("Login successful...");
//			double balance= rs.getDouble("balance");
//			System.out.println("Balance is : "+balance);
//		}else {
//			System.out.println("Logout failed...");
//		}
		PreparedStatement res=con.prepareStatement("select * from Bank ;");
		ResultSet rs=res.executeQuery();
		System.out.println("name"+"\t\t"+"password\t\tsalary\n");
		while(rs.next()) {
			String na=rs.getString("emp_name");
			String pa=rs.getString("emp_p");
			double sl=rs.getDouble("balance");
			System.out.println(na+"\t\t"+pa+"\t\t"+sl );
		}
		stmt.close();
		con.close();
		
	}

}
