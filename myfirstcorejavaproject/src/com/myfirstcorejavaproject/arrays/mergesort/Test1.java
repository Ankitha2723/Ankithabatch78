package com.myfirstcorejavaproject.arrays.mergesort;

import java.util.Arrays;

public class Test1 {
	static void divide(int[]arr) {
		if(arr.length==1) {
			return;
		}
		int[]left=new int[arr.length/2];
		int[] right=new int[arr.length-left.length];
		int i;
		for(i=0;i<left.length;i++) {
			left[i]=arr[i];
			
		}
		for(int j=0;j<right.length;j++){
			right[j]=arr[i++];
			
		}
		divide(left);
			System.out.println("left :"+ Arrays.toString(left));
			divide(right);
			System.out.println("right:"+Arrays.toString(right));
			
		mergesort(left,right,arr);
	}
	static void mergesort(int[]l,int[]r,int[]arr) {
		int i=0;
		int j=0;
		int k=0;
		while(i<l.length&&j<r.length) {
			if(l[i]<r[j]) {
				arr[k++]=l[i++];
			}else {
				arr[k++]=r[j++];
				
			}
		}
		//reaming elemnets add to the original array
		while(i<l.length) {
			arr[k++]=l[i++];
		}
		while(j<r.length) {
			arr[k++]=r[j++];
		}
	}

	public static void main(String[] args) {
		int[] arr = {8, 3, 6, 2, 7, 1, 5};
		divide(arr);
		System.out.println("After sorting");
		System.out.println(Arrays.toString(arr));
		
		
		// TODO Auto-generated method stub

	}

}
