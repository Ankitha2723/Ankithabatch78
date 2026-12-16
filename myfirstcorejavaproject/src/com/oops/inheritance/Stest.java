package com.oops.inheritance;
class Animallll{
	void sound() {
		System.out.println("Animals cannaot talk but can sound");
	}
	void walk() {
		System.out.println("Animals can walk and also run");
	}
}
class Dog6 extends Animallll{
	@Override
	void sound() {
		System.out.println("dog can bark");
	}
	
}

public class Stest {
//single inheritance
	public static void main(String[] args) {
		Dog6 d=new Dog6();
		d.sound();
		d.walk();
		
		// TODO Auto-generated method stub

	}

}
