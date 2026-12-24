package com.controller;

import com.jdbc.model.StudentData;

import jdbc.com.da.JdbcTest;
import jdbc.com.da.Jdbctest1;

public class Main {

	public static void main(String[] args) {
		Jdbctest1 jd=new Jdbctest1();
		StudentData s=new StudentData();
		s.setStno(12);
		s.setStname("anshu");
		s.setMarks(40);
		s.setBranch("ece");
	
		
	//	jd.insert(s);
		//jd.select(s);
		jd.callable();
		
		// TODO Auto-generated method stub

	}

}
