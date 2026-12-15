package com.myfirstcorejavaproject.arrays.binarysearch;

public class Test2 {
	// int[] a = {10, 20, 30, 40, 50, 60, 70};
	// int key = 40;

	public static void main(String[] args) {
		int[] a = { 10, 20, 30, 40, 50, 60, 70 };
		int key = 40;
		int index = division(a, key);
		if (index != -1) {
			System.out.println("Element found at index: " + index);
		} else {
			System.out.println("Element not found");
		}

		// TODO Auto-generated method stub

	}

	public static int division(int[] a, int key) {
		int low = 0;
		int high = a.length - 1;
		int count = 0;
		while (low <= high) {
			int mid = low + (high - low / 2);
			count++;
			if (key == a[mid]) {
				System.out.println(count);
				return mid;
			} else if (key < a[mid]) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}

		}
		System.out.println(count);
		return -1;
	}

}
