package jdbc.com.da;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Test {

	public static void main(String[] args) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch78","root","root");
		PreparedStatement pr=con.prepareStatement("insert into student values(?,?,?,?)");
		pr.setInt(1, 10);
		pr.setString(2, "mahitha");
		pr.setInt(3,50);
		pr.setString(4, "csd");
		int n=pr.executeUpdate();
		
		if(n>0) {
			System.out.println("values are succsfully inserted");
		}else {
			System.out.println("failes");
		}
		con.close();
		
		// TODO Auto-generated method stub

	}catch(Exception e) {
		System.out.println(e);
	}

}
}









