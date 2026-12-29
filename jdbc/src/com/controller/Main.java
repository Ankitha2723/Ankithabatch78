package com.controller;

import com.jdbc.model.StudentData;

import jdbc.com.da.JdbcTest;
import jdbc.com.da.Jdbctest1;

public class Main {

	public static void main(String[] args) {
		Jdbctest1 jd=new Jdbctest1();
		StudentData s=new StudentData();
		//
		
		//s.setStno(1);
		s.setStname("ANKITHAA");
		s.setMarks(90);
		//s.setBranch("ece");
	
		
	//	jd.insert(s);
		//jd.select(s);
		//jd.callable();
		//jd.updateById(1, s);
		jd.deleteById(1);
		
		// TODO Auto-generated method stub

	}

}
