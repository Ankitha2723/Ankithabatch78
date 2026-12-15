package com.myfirstcorejavaproject.arrays.mergesort;

public class Test5 {
	//Find the second-largest element using Bubble Sort

	public static void main(String[] args) {
		int[] a = {10, 5, 20, 8, 15};
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
				
			}
		}
		System.out.println(a[a.length-2]);
		// TODO Auto-generated method stub

	}

}
