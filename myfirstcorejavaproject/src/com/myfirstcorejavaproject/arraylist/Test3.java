package com.myfirstcorejavaproject.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test3 {
	//1.You have two sorted lists of student roll numbers. You need to merge them into one single list and sort it.

	//Task:
	//1. Create list1 = [1, 3, 5]
	//2. Create list2 = [2, 4, 6]
	//3. Merge both into a new ArrayList called merged

	//4. Print the final list as sorted

	public static void main(String[] args) {
		List<Integer>list1=new ArrayList<>();
		list1.add(1);
		list1.add(2);
		list1.add(5);
		List<Integer>list2=new ArrayList<>() ;
			list2.add(2);
			list2.add(4);
			list2.add(6);
			List<Integer>merge=new ArrayList<>();
			merge.addAll(list1);
			merge.addAll(list2);
			Collections.sort(merge);
			System.out.println(merge);
			
		}
		// TODO Auto-generated method stub

	}


