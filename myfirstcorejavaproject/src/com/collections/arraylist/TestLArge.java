package com.collections.arraylist;

import java.util.ArrayList;

public class TestLArge {

	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList<>();
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(10);
		list.add(78);
		list.add(60);
		int largest=list.get(0);
		int smallest=list.get(0);
		for(int i=0;i<list.size();i++) {
			if(list.get(i)>largest) {
				largest=list.get(i);
			}else if(list.get(i)<smallest) {
				smallest=list.get(i);
				
			}
		}
		System.out.println("largest element is:"+largest);
		System.out.println("smallest element is:"+smallest);
		// TODO Auto-generated method stub

	}

}
