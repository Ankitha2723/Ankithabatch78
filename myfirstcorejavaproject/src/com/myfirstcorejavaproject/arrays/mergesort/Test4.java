package com.myfirstcorejavaproject.arrays.mergesort;

import java.util.Arrays;

public class Test4 {
	//Write a Java program to print the array after every pass using Bubble Sort.

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {5, 3, 8, 2, 1};
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
			System.out.println(Arrays.toString(a));
		}
	}

}
