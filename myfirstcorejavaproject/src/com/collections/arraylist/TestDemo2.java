package com.collections.arraylist;

import java.util.ArrayList;

public class TestDemo2 {
	//Find the sum and average of all elements in an ArrayList.

	public static void main(String[] args) {
		ArrayList<Integer>li=new ArrayList<>();
		int sum=0;
		li.add(10);
		li.add(20);
		li.add(40);
		li.add(40);
		li.add(70);
		for(int num:li) {
			 sum=sum+num;
			
		}
		//for(int i=0;i<li.size();i++){
		//sum=sum+li.get(i);
	//}
		double avg= (double)sum/li.size();
		System.out.println(sum);
		System.out.println(avg);
		

	}

}
