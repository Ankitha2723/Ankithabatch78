package com.myfirstcorejavaproject.arrays.mergesort;

import java.util.Arrays;

public class Test9 {
	//Remove duplicate elements using Bubble Sort

	public static void main(String[] args) {
		int[] a = {4, 2, 4, 1, 2, 5};
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[i]==a[j]) {
					break;
				}
				
				}
			System.out.println(Arrays.toString(a));
			}
		}
		// TODO Auto-generated method stub

	}


