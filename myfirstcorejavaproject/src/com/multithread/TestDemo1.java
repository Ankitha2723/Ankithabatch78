package com.multithread;
class TestThread extends Thread{
	@Override
	public void run() {
		System.out.println("run");
		
	}
}

public class TestDemo1 {

	public static void main(String[] args) {
		TestThread tr=new TestThread();
		tr.start();
		tr.start();
		// TODO Auto-generated method stub

	}

}
