package com.collections.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LaptopTest {

	public static void main(String[] args) {
		Laptop l1 = new Laptop("HP Pavilion", "HP", "Silver", 55000);
		Laptop l2 = new Laptop("MacBook Air M3", "Apple", "Midnight", 110000);
		Laptop l3 = new Laptop("Inspiron 15", "Dell", "Black", 60000);
		Laptop l4 = new Laptop("ThinkPad E14", "Lenovo", "Black", 65000);
		Laptop l5 = new Laptop("VivoBook 15", "Asus", "Blue", 48000);
		Laptop l6 = new Laptop("Galaxy Book 4", "Samsung", "Gray", 70000);
		Laptop l7 = new Laptop("Pavilion 14", "HP", "Gold", 58000);
		Laptop l8 = new Laptop("Acer Aspire 5", "Acer", "Silver", 45000);
		Laptop l9 = new Laptop("MSI Modern 15", "MSI", "Black", 52000);
		Laptop l10 = new Laptop("Surface Laptop 5", "Microsoft", "Platinum", 95000);
		List<Laptop> lists = new ArrayList<>();
		lists.add(l1);
		lists.add(l2);
		lists.add(l3);
		lists.add(l4);
		lists.add(l5);
		lists.add(l6);
		lists.add(l7);
		lists.add(l8);
		lists.add(l9);
		lists.add(l10);
		Comparator<Laptop> c = new Comparator<Laptop>() {

			@Override
			public int compare(Laptop o1, Laptop o2) {
				if (o1.getPrice() < o2.getPrice()) {
					return -1;
				} else if (o1.getPrice() > o2.getPrice()) {
					return 1;
				} else {
					return 0;
				}

			}

		};
		Collections.sort(lists, c);
		for (Laptop l : lists) {
			System.out.println(l);
		}

		// TODO Auto-generated method stub

	}

}
