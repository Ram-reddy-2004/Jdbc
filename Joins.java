package jdbc;
import java.util.*;
import java.sql.*;
public class Joins {

	public static void main(String[] args) throws Exception{
		Scanner s= new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/product";
		String username="root";
		String password="ramBp123@";
		String query="select * from players left join p_details on players.p_id=p_details.jersy_no where no_matches > 5 union select * from players right join p_details on players.p_id=p_details.jersy_no where no_matches < 5;";
		Connection con= DriverManager.getConnection(url,username,password);
		PreparedStatement ps = con.prepareStatement(query);
		ResultSet rs=ps.executeQuery();
		System.out.println("p_idd\tp_name\tp_team_name\tno_matches\tp_address\tjersy_no");
		System.out.println();
		while(rs.next()) {
			int p_id=rs.getInt("p_id");
			String p_name=rs.getString("p_name");
			String p_team_name=rs.getString("p_team_name");
			int no_matches=rs.getInt("no_matches");
			String p_address=rs.getString("p_address");
			int jersy_no=rs.getInt("jersy_no");
			System.out.println(p_id+"\t"+p_name+"\t"+p_team_name+"\t\t"+no_matches+"\t\t"+p_address+"\t\t"+jersy_no);
		}
		System.out.println("\n.......Done............");
	}

}
