package com.collections.arraylist;

import java.util.ArrayList;
import java.util.List;

public class TestDemo3 {
	//Find the second-largest element.

	public static void main(String[] args) {
		List<Integer>l=new ArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		l.add(60);
		 int largest = Integer.MIN_VALUE;
	        int secondLargest = Integer.MIN_VALUE;
	
		for(int i=0;i<l.size();i++) {
			int num = l.get(i);
			if(num>largest) {
				secondLargest=largest;
				largest=num;
				
			}else if(num>secondLargest&&num!=largest) {
				secondLargest=num;
			}
		}
			if (secondLargest == Integer.MIN_VALUE) {
	            System.out.println("Second largest element does not exist");
	        } else {
	            System.out.println("Second largest = " + secondLargest);
	        }
		}
		
		

	

}
