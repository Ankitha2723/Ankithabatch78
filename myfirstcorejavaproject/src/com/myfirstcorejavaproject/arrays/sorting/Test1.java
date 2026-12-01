package com.myfirstcorejavaproject.arrays.sorting;

import java.util.Arrays;

public class Test1 {
	//Sort an array in ascending order.using bubble sort

	public static void main(String[] args) {
		int[] a= {6,1,3,9,7,4};
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[j]<a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
		// TODO Auto-generated method stub

	}

}
