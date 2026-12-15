package com.myfirstcorejavaproject.arraylist;

import java.util.ArrayList;

public class Test {

	public static void main(String[] args) {
		ArrayList<Integer>li=new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(5);
		int largest=li.get(0);
		for(int num:li) {
			if(num>largest) {
				largest=num;
			}
		}
		System.out.println("Arraylist:"+li);
		System.out.println("largest:"+largest);
		// TODO Auto-generated method stub

	}

}
