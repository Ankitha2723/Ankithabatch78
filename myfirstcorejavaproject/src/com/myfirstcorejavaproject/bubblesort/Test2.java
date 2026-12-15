package com.myfirstcorejavaproject.bubblesort;

import java.util.Arrays;

public class Test2 {
	//Count the total number of comparisons.

	public static void main(String[] args) {
		int [] array= {3,7,9,1,4,6};
		int count=0;
		for(int i=0;i<array.length-1;i++) {
			for(int j=0;j<array.length-1-i;j++) {
				count++;
				if(array[j]<array[j+1]) {
					int temp=array[j];
					array[j]=array[j+1];
					array[j+1]=temp;
				}
				
			}
		}
		System.out.println(Arrays.toString(array));
		// TODO Auto-generArrays.toStringated method stub
          System.out.println(count);
	}

}
