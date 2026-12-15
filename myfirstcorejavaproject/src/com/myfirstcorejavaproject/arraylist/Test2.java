package com.myfirstcorejavaproject.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Test2 {
	//missing numbers

	public static void main(String[] args) {
		List<Integer>li=new ArrayList<>();
		li.add(2);
		li.add(4);
		li.add(6);
		li.add(8);
		int max=8;
		for(int i=2;i<=max;i++) {
			if(!li.contains(i)) {
				System.out.println(i);
			}
		}
		
		
		// TODO Auto-generated method stub

	}

}
