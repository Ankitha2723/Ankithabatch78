package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		ComparableMobile m1 = new ComparableMobile("iPhone 16", "Apple", "Black", 80000);
		ComparableMobile m2 = new ComparableMobile("Galaxy S24", "Samsung", "Blue", 75000);
		ComparableMobile m3 = new ComparableMobile("Nord CE4", "OnePlus", "Green", 25000);
		ComparableMobile m4 = new ComparableMobile("Note 13", "Redmi", "White", 18000);
		ComparableMobile m5 = new ComparableMobile("V30", "Vivo", "Purple", 30000);
		ComparableMobile m6 = new ComparableMobile("Reno 12", "Oppo", "Silver", 35000);
		ComparableMobile m7 = new ComparableMobile("Narzo 70", "Realme", "Yellow", 16000);
		ComparableMobile m8 = new ComparableMobile("Edge 50", "Motorola", "Black", 28000);
		ComparableMobile m9 = new ComparableMobile("Poco X6", "Poco", "Blue", 22000);
		ComparableMobile m10 = new ComparableMobile("Zenfone 10", "Asus", "Red", 55000);
		List<ComparableMobile>list=new ArrayList<>();
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		list.add(m5);
		list.add(m6);
		list.add(m7);
		list.add(m8);
		list.add(m9);
		list.add(m10);
		Collections.sort(list);
		for( ComparableMobile l:list) {
			System.out.println(l);
		}
		

		// TODO Auto-generated method stub

	}

}
