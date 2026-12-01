package com.myfirstcorejavaproject.arrays.mergesort;

import java.util.Arrays;

public class Test2 {
	static void divide(int[]a) {
		if(a.length==1) {
			return;
		}
		int []left=new int[a.length/2];
		int []right=new int[a.length-left.length];
		int i;
		for(i=0;i<left.length;i++) {
			left[i]=a[i];
		}
		for(int j=0;j<right.length;j++) {
			right[j]=a[i++];
		}
		divide(left);
		System.out.println(Arrays.toString(left));
		divide(right);
		System.out.println(Arrays.toString(right));
		mergesort(left,right,a);
		
	}
	static void mergesort(int[]l,int[]r,int[]a) {
		int i=0;
		int j=0;
		int k=0;
		while(i<l.length&&j<r.length) {
		if(l[i]<r[j]) {
			a[k++]=l[i++];
		}else {
			a[k++]=r[j++];
		}
			
		}
		while(i<l.length) {
			a[k++]=l[i++];
			
		}
		while(j<r.length) {
			a[k++]=r[j++];
			
		}
	}

	public static void main(String[] args) {
		int[] a={12, 5, 9, 2, 15, 7, 3};
		divide(a);
		System.out.println(Arrays.toString(a));
		
		
		
		// TODO Auto-generated method stub

	}

}
