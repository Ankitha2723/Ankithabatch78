package jdbc.com.da;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcTest {
	public void insert() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch78","root","root");
			PreparedStatement pr=con.prepareStatement("insert into student values(?,?,?,?)");
			pr.setInt(1, 11);
			pr.setString(2, "manisha");
			pr.setInt(3,50);
			pr.setString(4, "cse");
			int n=pr.executeUpdate();
			if(n>0) {
				System.out.println("values are executed");
			}else{
				System.out.println("failed");
			
			}
			con.close();
			
			
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}
	public void select() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch78","root","root");
			PreparedStatement pr=con.prepareStatement("select * from student");
					
			ResultSet re=pr.executeQuery();
			while(re.next()) {
				System.out.println(re.getInt(1) + " ");
				System.out.println(re.getString(2)+ " ");
				System.out.println(re.getInt(3)+ " ");
				System.out.println(re.getString(4)+ " ");


				
			}
			con.close();
			
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
