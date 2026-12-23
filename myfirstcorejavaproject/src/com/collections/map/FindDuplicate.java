package com.collections.map;

import java.util.HashMap;
import java.util.HashSet;

public class FindDuplicate {

	public static void main(String[] args) {
		HashMap<Integer,String>map=new HashMap<>();
          map.put(1, "Apple");
          map.put(2, "banana");
          map.put(3, "banana");
          map.put(4, "orange");
          map.put(5, "grapes");
          HashSet<String>str=new HashSet<>();
          for(String value:map.values()) {
        	  if(!str.add(value)) {
        		  System.out.println(value);
        	  }
        	  
          }
	}

}
