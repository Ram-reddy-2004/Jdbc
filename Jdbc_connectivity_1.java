package jdbc;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.PreparedStatement;
public class Jdbc_connectivity_1 {

	public static void main(String[] args) throws Exception{
		Scanner s = new Scanner(System.in);
		//create mysql driver..
		Class.forName("com.mysql.cj.jdbc.Driver");
		//create connection..
		String url="jdbc:mysql://localhost:3306/college";
		String username="root";
		String password="ramBp123@";
		Connection con= DriverManager.getConnection(url,username,password);
		
		//create statement
		Statement stmt=con.createStatement();
		//execute Query
		
//		boolean created = stmt.execute("create table program1(s_no int,s_name varchar(20),age int, Department varchar(10));");
//		System.out.println(created);
//		int rows=stmt.executeUpdate("insert into program1 values (1,'ram',21,'CSE'),(2,'Haribabu',21,'AI'),(3,'Hari',32,'ECE');");
//		System.out.println(rows+"rows created...");
		System.out.print("Enter how many records u wanna add : ");
		int count=s.nextInt();
		s.nextLine();
		for(int i=0;i<count;i++) {
			System.out.print("Enter S.no: ");
			int s_no=s.nextInt();
			s.nextLine();
			System.out.print("Enter name : ");
			String name=s.nextLine();
			System.out.print("Enter age : ");
			int age_v=s.nextInt();
			s.nextLine();
			System.out.print("Enter Department: ");
			String department=s.nextLine();
			
			String query="insert into program1 values("+s_no+",'"+name+"',"+age_v+",'"+department+"');";
			stmt.executeUpdate(query);
		}
			//System.out.println(query);
		//stmt.executeUpdate("update program1 set s_name='hbabu' where s_no=2;");
		
		ResultSet rs=stmt.executeQuery("select * from program1;");
		System.out.println("s_no\t\ts_name\t\tage\t\tDepartment");
		System.out.println();
		while(rs.next()) {
			int s_no=rs.getInt("s_no");
			String s_name=rs.getString("s_name");
			int age=rs.getInt("age");
			String dept = rs.getString("Department");
			System.out.println(s_no+"\t\t"+s_name+"\t\t"+age+"\t\t"+dept);
		}
		//close connection
		con.close();

	}

}
