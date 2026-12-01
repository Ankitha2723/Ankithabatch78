package com.myfirstcorejavaproject.arrays.selectionsor;

import java.lang.reflect.Array;
import java.util.Arrays;
//sort the even numbers

public class Test7 {

	public static void main(String[] args) {
		int[] a =  {8, 3, 6, 1, 4, 7, 2};
		int temp;
		for(int i=0;i<a.length-1;i++) {
			if(a[i]%2==0) {
				int min=i;
			
				for(int j=i+1;j<a.length;j++) {
					if(a[j]%2==0&&a[j]<a[min]) {
						min=j;
					}
				}
				temp=a[i];
				a[i]=a[min];
				a[min]=temp;
			}
		}
		System.out.println(Arrays.toString(a));
		// TODO Auto-generated method stub

	}

}
