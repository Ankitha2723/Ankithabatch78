package com.jdbc.model;

public class StudentData {
	private int stno;
	private String stname;
	private int marks;
	private String branch;
	public int getStno() {
		return stno;
	}
	public void setStno(int stno) {
		this.stno = stno;
	}
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String  toString() {
		return stno+":"+stname+":"+marks+":"+branch;
	}

}
