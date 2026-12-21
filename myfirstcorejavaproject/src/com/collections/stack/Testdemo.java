package com.collections.stack;

import java.util.Stack;

public class Testdemo {
	//Write a Java program to check if a given string of brackets (), {}, [] is valid using a Stack.
	//Push opening brackets into the stack and pop when a matching closing bracket is found.
	//If stack is empty at the end, print true, otherwise print false.

	public static void main(String[] args) {
		String str="{[()]}";
		Stack<Character> stack=new Stack<>();
		for(int i=0;i<str.length();i++) {
			
				char ch=str.charAt(i);
				if(ch=='{'||ch =='['||ch=='(' ){
					stack.push(ch);
					
				}else if(!stack.isEmpty() &&ch==')'&&(stack.peek()=='(') ||ch=='}'&&(stack.peek()=='{')  ||ch==']'&&(stack.peek()=='[')){
								
                         stack.pop();
					    }
						else {
							System.out.println(false);
							return;
						}
				
						
	
	}
		System.out.println(stack.isEmpty());

}
}