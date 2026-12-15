package com.myfirstcorejavaproject.arrays;

import java.util.Arrays;

public class Demo20 {
	static void reverseArray(int[]arr,int start,int end) {
		int temp=0;
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8};
		int start=0;
		int end=arr.length-1;
		reverseArray(arr,start,end);
		System.out.println("After sorting array"  + Arrays.toString(arr));
		
		
		// TODO Auto-generated method stub

	}
	

}
