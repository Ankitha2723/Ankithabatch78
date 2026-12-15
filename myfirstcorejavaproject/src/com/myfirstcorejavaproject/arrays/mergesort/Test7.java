package com.myfirstcorejavaproject.arrays.mergesort;

public class Test7 {
	
//Check whether an array is already sorted using Bubble Sort.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 6, 3, 4, 5};



        boolean swapped = false;

        for (int i = 0; i < a.length - 1; i++) {

            swapped = false;

            for (int j = 0; j < a.length - 1 - i; j++) {

                if (a[j] > a[j + 1]) {

                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;

                    swapped = true;
                }
            }

            if (swapped == false) {
                break;
            }
        }

        if (swapped == false) {
            System.out.println("Array is already sorted");
        } else {
            System.out.println("Array was not sorted initially");
        }
    }
}

	


