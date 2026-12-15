package com.myfirstcorejavaproject.arrays.mergesort;

import java.util.Arrays;

public class Test8 {
	//Find the largest and smallest elements using Bubble Sort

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
				System.out.println(Arrays.toString(a));
				System.out.println(a[0]);
				System.out.println(a[a.length-1]);
				// TODO Auto-generated method stub

			}

		}

	


