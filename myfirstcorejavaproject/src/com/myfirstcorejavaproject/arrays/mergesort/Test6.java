package com.myfirstcorejavaproject.arrays.mergesort;

public class Test6 {
	//Find the number of swaps required to sort an array in ascending order using Bubble Sort.

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {4, 3, 2, 1};
		int count=0;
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
		System.out.println(count);
	}

}
