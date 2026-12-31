package com.multithread; 
class Joinjs1 extends Thread{
	@Override
	public void run() {
		for(int  i=0;i<=50;i++) {
			System.out.println("thread1 :"+" "+i);
		}
	}
}
class Joinjs2 extends Thread{
	Joinjs3 j3;
	public Joinjs2(Joinjs3 j32) {
		this.j3=j32;
		// TODO Auto-generated constructor stub
	}
	@Override
	public void run() {
		for(int i=50;i<=100;i++) {
			if(i==70) {
			
		try {
			j3.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			}
		
		
			System.out.println("thread2 :"+ " "+i);
		
	}
}
}

class Joinjs3 extends Thread{
	@Override
	public void run() {
		for(int i=100;i<=150;i++) {
			System.out.println("thread3:"+" "+i);
		}
	}
}

public class ThreadJoinDemo {

	public static void main(String[] args) {
		Joinjs1 j1=new Joinjs1();
		Joinjs3 j3=new Joinjs3();
		Joinjs2 j2=new Joinjs2(j3);
		
		j1.start();
		j2.start();
		j3.start();
		
		// TODO Auto-generated method stub

	}

}
