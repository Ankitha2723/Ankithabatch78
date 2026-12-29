package jdbc.com.da;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;

import com.b789.utility.DbConnection;
import com.jdbc.model.StudentData;

public class Jdbctest1 implements JdbcexampleInterface {
	
	
	
	public void insert(StudentData s) {
		Connection con;
		
		 
		try {
			con=DbConnection.getconnection();
			
			
			PreparedStatement pr=con.prepareStatement("insert into student values(?,?,?,?)");
			pr.setInt(1,s.getStno());
			pr.setString(2,s.getStname());
			pr.setInt(3,s.getMarks());
			pr.setString(4,s.getBranch());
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
		Connection con;
		
		try {
			con=DbConnection.getconnection();
			
			
	      PreparedStatement pr=con.prepareStatement("select * from student");
					
			ResultSet re=pr.executeQuery();
			while(re.next()) {
				System.out.println(re.getInt(1) + " "+re.getString(2)+ " "+re.getInt(3)+ " "+re.getString(4)+ " ");
				//System.out.println(re.getString(2)+ " ");
				//System.out.println(re.getInt(3)+ " ");
				//System.out.println(re.getString(4)+ " ");


				
			}
			con.close();
			
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
		public void callable() {
			Connection con;
		
			try {
			con=DbConnection.getconnection();
			CallableStatement cs=con.prepareCall("{call batch78.new_procedure20(?)}");
			cs.registerOutParameter(1, Types.INTEGER);
			cs.execute();
			int n = cs.getInt(1);
			System.out.println(n);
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
		
			
		
		@Override
		public void updateById(int id, StudentData s) {
			Connection con;
			try {
				con=DbConnection.getconnection();
				PreparedStatement pr=con.prepareStatement("update student set name=?,marks=? where id=?");
				
				pr.setString(1,s.getStname());
				pr.setInt(2,s.getMarks());
				pr.setInt(3,id);
				int n=pr.executeUpdate();
				if(n>0) {
					System.out.println(n+": rows are effected");
				}else {
					System.out.println("failed");
				}
				
				
		
			}catch(Exception e) {
				System.out.println(e);
			}
			// TODO Auto-generated method stub
			
		}
		public void deleteById(int id) {
		   Connection con;
		   try {
			   con=DbConnection.getconnection();
		   PreparedStatement pr=con.prepareStatement("delete  from student where id=?");
		   pr.setInt(1,1);
		   int n=pr.executeUpdate();
		   if(n>0) {
				System.out.println(n+": rows are effected");
			}else {
				System.out.println("failed");
			}
			
			
	
		}catch(Exception e) {
			System.out.println(e);
		}
		   
		   
			
		}
		

}



