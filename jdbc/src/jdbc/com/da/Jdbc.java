package jdbc.com.da;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Jdbc {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch78","root","root");
			Statement st=con.createStatement();
			int n=st.executeUpdate("insert into student values(1,'Ankitha',20,'CSE')");
			if(n>0) {
				System.out.println("insertion is succsfull");
			}else {
				System.out.println("failed");
			}
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}
		

	}

}
