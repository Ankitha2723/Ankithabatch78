package com.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class TeLinkedlist {
	//write a Java program to reverse a given number by storing its digits in a LinkedList and then reversing the list manually.

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter  a number");
		int num=sc.nextInt();
		ArrayList<Integer>li=new ArrayList<>();
		while(num>0) {
			
			li.add(num%10);
			num=num/10;
				}
		for(int digit:li) {
			System.out.print(digit);
		}
		
		
		
		
		// TODO Auto-generated method stub

	}

}
