package com.myfirstcorejavaproject.arrays.binarysearch;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
		int[] a = {10, 20, 30, 40, 50, 60, 70, 80, 90};
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a element size");;
		int key=sc.nextInt();
		int index=divide(a,key);
		System.out.println(index);
		
		// TODO Auto-generated method stub

	}
	public static int  divide(int []a,int key) {
		int low=0;
		int high=a.length-1;
		while(low<=high) {
			int mid=low+(high-low)/2;
			if(a[mid]==key) {
				return mid;
			}else if(key<a[mid]) {
				high=mid-1;
				
			}else {
				low=mid+1;
			}
			
		}
		
		
		return -1;
		
		
	}

}
