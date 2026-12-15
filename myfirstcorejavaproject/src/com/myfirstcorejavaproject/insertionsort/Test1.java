package com.myfirstcorejavaproject.insertionsort;

import java.util.Arrays;

public class Test1 {

	public static void main(String[] args) {

		int[] a = { 10, 30, 40, 20 };

		int temp;

		for (int i = 1; i < a.length; i++) {

			temp = a[i];

			int j = i;

			while (j > 0 && a[j - 1] > temp) {

				a[j] = a[j - 1];

				j = j - 1;
			}

			a[j] = temp;
		}

		System.out.println(Arrays.toString(a));
	}
}