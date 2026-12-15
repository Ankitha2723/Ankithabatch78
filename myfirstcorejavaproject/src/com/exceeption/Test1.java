package com.exceeption;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
		System.out.println("enter  first number");
		String str1=sc.nextLine();
		System.out.println("enter second number");
		String str2=sc.nextLine();
		
		int num1=Integer.parseInt(str1);
		int num2=Integer.parseInt(str2);
		int result=num1/num2;
		System.out.println(result);
		}catch(ArithmeticException e) {
			System.out.println( "in catch 1");
		}
		catch(NumberFormatException e) {
			System.out.println(e);
		}
		try {
			int[] array= {10,3,7,9,4};
			System.out.println(array[5]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.err.println(e);
			
		}
				
			
		////int [] array= {2,5,8,4,1};
		
		// TODO Auto-generated method stub

	}

}

