package com.myfirstcorejavaproject.arrays;

import java.util.Arrays;

public class Demo24 {

	static void reverseArray(int[] a, int left, int right) {
		int temp = 0;
		while (left < right) {
			temp = a[left];
			a[left] = a[right];
			a[right] = temp;
			left++;
			right--;
		}
	}

	public static void main(String[] args) {
		int[] a = { 10, 20, 30, 40, 50,60 };
		int left =  a.length / 2;;
		int right = a.length - 1;
		reverseArray(a, left, right);
		System.out.println("after sorting" + Arrays.toString(a));
		// TODO Auto-generated method stub

	}

}

// TODO Auto-generated method stub

// TODO Auto-generated method stub

// TODO Auto-generated method stub
