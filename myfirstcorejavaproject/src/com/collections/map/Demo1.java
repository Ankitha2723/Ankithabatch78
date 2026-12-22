package com.collections.map;

import java.util.HashMap;
import java.util.Map;

public class Demo1 {

	public static void main(String[] args) {
	String str="java is simple java is robust";
	String[]word=str.split(" ");
	HashMap<String,Integer>map=new HashMap<>();
	for(String w:word) {
		map.put(w, map.getOrDefault(w,0)+1);
	}
	System.out.println(map);

	
	
	
	
	}

}