package com.myfirstcorejavaproject.arrays.binarysearch;

public class Test3 {
	//find the first accurance vallue

    public static int firstOccurrence(int[] a, int key) {

        int low = 0;
        int high = a.length - 1;
        int result = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (a[mid] == key) {
                result = mid;
                high = mid - 1;
            } 
            else if (key < a[mid]) {
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] a = {10, 20, 20, 20, 30, 40, 50};
        int key = 20;

        int index = firstOccurrence(a, key);

        if (index != -1) {
            System.out.println("First occurrence at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}