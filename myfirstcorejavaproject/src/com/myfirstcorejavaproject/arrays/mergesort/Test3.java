package com.myfirstcorejavaproject.arrays.mergesort;

import java.util.Arrays;

public class Test3 {
	//Count the total number of swaps

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			
				int [] array= {3,7,9,1,4,6};
				int count=0;
				for(int i=0;i<array.length-1;i++) {
					for(int j=0;j<array.length-1-i;j++) {
						
						if(array[j]>array[j+1]) {
							int temp=array[j];
							array[j]=array[j+1];
							array[j+1]=temp;
							count++;
						}
						
					}
				}
				System.out.println(Arrays.toString(array));
				// TODO Auto-generArrays.toStringated method stub
		          System.out.println(count);
			}

		}

	


