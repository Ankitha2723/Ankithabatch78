package com.exceeption;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//arthematic exception
		try {
			int a=10/0;
		}catch(ArithmeticException e) {
			System.err.println("Arthematicecception:" + e);
		}
		//array out of bound index
		try {
			int[]a= {10,20,30};
			System.out.println(a[5]);
			
		}catch(ArrayIndexOutOfBoundsException e) {
			System.err.println(e);
			
		}
		//null pointer exception
		try {
			String str=null;
			System.out.println(str.length());
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		//inputmissmatch exception
		try {
			System.out.println("enter a number");
             int num=sc.nextInt();
		}catch(InputMismatchException e) {
			System.err.println(e.getMessage());
		}
		//String out of bound exception
		try {
			String str="java is simple";
			System.out.println(str.charAt(16));
		}catch(StringIndexOutOfBoundsException e) {
			System.err.println(e);
		}
		finally {
			System.out.println("hello");
		}
		// TODO Auto-generated method stub

	}

}
