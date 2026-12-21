package com.collections.stack;

public class Test {

	public static void main(String[] args) {
		Object[]obj= {10,20,new Object[] {10,20,30},new Object[] {50,60}};
		int sum=0;
		for(int i=0;i<obj.length;i++) {
			if(obj[i] instanceof Integer) {
				sum=sum+(Integer)obj[i];
			}else if(obj[i] instanceof Object) {
				Object[]arr=(Object[])obj[i];
				for(int j=0;j<arr.length;j++) {
					sum=sum+(Integer)arr[j];
				}
				
			}
		}
		System.out.println(sum);
		
		// TODO Auto-generated method stub

	}

}
