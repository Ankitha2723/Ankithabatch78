package com.multithread;
class Student extends Thread{
	String name;
	double attendance;
	Student(String name,double attendance){
		this.name=name;
		this.attendance=attendance;
				
				
	}
	public void run() {
		System.out.println(name+":"+attendance);
	}
}

public class Test1 {

	public static void main(String[] args) {
		Student s1=new Student("mahitha",90);
		Student s2=new Student("Ankitha",90);

		s1.start();
		s2.start();
		
		// TODO Auto-generated method stub

	}

}
