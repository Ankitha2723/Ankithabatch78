package com.collections;

import com.myfirstcorejavaproject.Mobile;

public class ComparableMobile implements Comparable<ComparableMobile> {
	private String model;
	private String brand;
	private String colour;
	private double price;
	@Override
	public String toString() {
		return "Mobile [ model="+model+",brand="+brand+",colour="+colour+",price="+price+"]";
	}
	public  ComparableMobile(String model,String brand,String colour,double price) {
		this.model=model;
		this.brand=brand;
		this.colour=colour;
		this.price=price;
		
	}
	
	@Override
	public int compareTo(ComparableMobile o) {
		if(this.price<o.price) {
			return -1;
		}else if(this.price>o.price) {
			return 1;
		}else {
			return 0;
		}
		// TODO Auto-generated method stub
		
	}
	
	

}
