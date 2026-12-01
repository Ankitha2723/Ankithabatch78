package com.myfirstcorejavaproject.arrays.selectionsor;

import java.util.Arrays;

public class Test9 {

	public static void main(String[] args) {
		
				int [] array=  {8, -3, 6, 0, 4, -7, 2};
				int temp;
				for(int i=0;i<array.length-1;i++) {
					if(array[i]<0) {
						int min=i;
						for(int j=i+1;j<array.length;j++) {
							if(array[j]<0&&array[j]<array[min]) {
								min=j;
								
							}
						}
						temp=array[i];
						array[i]=array[min];
						array[min]=temp;
						
						
						
					}
				}
				System.out.println(Arrays.toString(array));
				// TODO Auto-generated method stub

			}

		}

		// TODO Auto-generated method stub

	


