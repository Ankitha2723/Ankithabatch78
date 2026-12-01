package com.myfirstcorejavaproject.arrays.sorting;

import java.util.Arrays;

public class Test3 {

	public static void main(String[] args) {
		int count=0;
		int[] a = {5, 2, 5, 1, 3, 2, 1};
		for(int i=0;i<a.length-1;i++) {
			
			for(int j=0;j<a.length-1-i;j++) {
				
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					count++;
				}
			}
		}
		System.out.println(Arrays.toString(a));
		System.out.println(count);
		// TODO Auto-generated method stub

	}

}
