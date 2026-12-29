package com.multithread;
class Loading extends Thread{
	
	 @Override
public void run() {

	try {
		for(int i=1;i<=5;i++) {
			
		Thread.sleep(1000);
		System.out.println("loading");
			
		}
			
}catch(Exception e) {
	System.out.println(e);
}
	 }
}
	class PleaseWait extends Thread{
		
	@Override
		public void run() {
		try {
			for(int i=1;i<=3;i++) {
				Thread.sleep(2000);
			
				System.out.println("Please wait......");
			}
		
	}catch(Exception e) {
		System.out.println(e);
	}
	}
	}
	

public class Loadingscreen {

	public static void main(String[] args) {
		Loading l=new Loading();
		PleaseWait p=new PleaseWait();
		l.start();
		p.start();
	}
		
	
		// TODO Auto-generated method stub

	}


