package com.myfirstcorejavaproject.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Test4 {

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
			for(int i=0;i<list1.size();i++) {
				merge.add(list1.get(i));
			}
			for(int i=0;i<list2.size();i++) {
				merge.add(list2.get(i));
				
			}
			for(int i=0;i<merge.size();i++) {
				for(int j=i+1;j<merge.size();j++) {
					if(merge.get(i)>merge.get(j)) {
						int temp=merge.get(i);
						int temp1=merge.get(j);
						merge.set(i,temp1);
						merge.set(j, temp);
						
					}
				}
			}
			System.out.println(merge);
		// TODO Auto-generated method stub

	}

}
