package com.collections.arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseArray {

	public static void main(String[] args) {
		ArrayList<Integer>l=new ArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		///method 2:
		Collections.reverse(l);
		System.out.println(l);
		////mothod 1:
		//ArrayList<Integer>reverse=new ArrayList<>();
		//for (int i = l.size() - 1; i >= 0; i--){
			//reverse.add(l.get(i));
		//
		//
		//System.out.println(reverse);
		// TODO Auto-generated method stub

	}

}
