package com.myfirstcorejavaproject.arraylist;

import java.util.ArrayList;

public class Test1 {

	public static void main(String[] args) {


				ArrayList<Integer>li=new ArrayList<>();
				li.add(10);
				li.add(20);
				li.add(30);
				li.add(40);
				li.add(5);
				int largest=li.get(0);
				int secondlargest=li.get(0);
				for(int num:li) {
					if(num>largest) {
						secondlargest=largest;
						largest=num;
					}else if(num>secondlargest &&num!=largest) {
						secondlargest=num;
						
					}
				}
				System.out.println("Arraylist:"+li);
				System.out.println("largest:"+largest);
				System.out.println("secondhighest:"+secondlargest);
				// TODO Auto-generated method stub

			}

		}

		// TODO Auto-generated method stub

	


