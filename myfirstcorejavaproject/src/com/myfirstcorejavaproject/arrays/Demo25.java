package com.myfirstcorejavaproject.arrays;

import java.util.Arrays;
// Reverse an array without using a temporary variable.code

public class Demo25 {

	

			static void reverseArray(int[] a, int left, int right) {
				int temp = 0;
				while (left < right) {
					a[left]= a[left]+a[right];
					a[right] = a[left]-a[right];
					a[left] = a[left]-a[right];
					left++;
					right--;
				}
			}

			public static void main(String[] args) {
				int[] a = { 10, 20, 30, 40, 50 };
				int left =  0;
				int right = a.length - 1;
				reverseArray(a, left, right);
				System.out.println("after sorting" + Arrays.toString(a));
				// TODO Auto-generated method stub

			}

		}

		


