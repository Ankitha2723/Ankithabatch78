package com.oops.inheritance;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDemoo {

	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		
		Connection con=null;
		Statement st=null;
		ResultSet rs=null;
		try {
			// step1:load the driver class
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class succesfully loaded");
			//step2:establish the connection object info
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch78","root","root");
			System.out.println("connection Esatablished");
			//statement creation
			st=con.createStatement();
			String sql="select * from emp";
			rs=st.executeQuery(sql);
			while(rs.next()) {
				System.out.print(rs.getInt(1)+" ");
				System.out.print(rs.getString(2)+ " ");
				System.out.print(rs.getString(3)+" ");
				System.out.print(rs.getString(4)+" ");
				System.out.println();
				System.out.println("----------------------------");
				
				
			}
			
		}finally {
			if(rs!=null) {
				rs.close();
			}
			if(st!=null) {
				st.close();
			}
			if(con!=null) {
				con.close();
			}
		}
		
		
		// TODO Auto-generated method stub

	}

}
