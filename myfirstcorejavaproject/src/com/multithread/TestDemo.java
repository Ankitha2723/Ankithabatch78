package com.multithread;
class Even extends Thread{
	public void run() {
		System.out.println("even numbers");
		
	
	
	for(int i=2;i<=20;i+=2) {
		System.out.print(i+" ");
	}
}
}
class Odd extends Thread{
	public void run() {
		System.out.println("odd numbers");
		
	
  for(int i=1;i<=19;i+=2) {
	  System.out.print(i + " ");
  }
	  
  }
		// TODO Auto-generated method stub

}

public class TestDemo {

	public static void main(String[] args) {
		Even e1=new Even();
		Odd o1=new Odd();
		e1.start();
		o1.start();
		// TODO Auto-generated method stub

	}

}
