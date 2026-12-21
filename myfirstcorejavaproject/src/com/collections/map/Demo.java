package com.collections.map;

import java.util.HashMap;

public class Demo {

	public static void main(String[] args) {
		String str="hello";
	HashMap<Character,Integer>map=new HashMap<>();
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(map.containsKey(ch)) {
			map.put(ch, map.get(ch)+1);
			
		}else {
			map.put(ch, 1);
		}
		
		
	}
	for(char ch:map.keySet()) {
		System.out.println(ch + "-->"+ map.get(ch));
	}
		// TODO Auto-generated method stub

	}

}
