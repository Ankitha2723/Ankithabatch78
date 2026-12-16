package com.oops.inheritance;

class Animallll1{
	void sound() {
		System.out.println("Animals cannaot talk but can sound");
	}
	void walk() {
		System.out.println("Animals can walk and also run");
	}
}
class Dog7 extends Animallll1{
	@Override
	void sound() {
		System.out.println("dog can bark");
	}
	
}
class BabyDog extends Dog7{
	@Override
	void sound() {
		System.out.println("dog can sound uff uff");
	}
	
	
}



public class TestMultiLevel {

	public static void main(String[] args) {
		BabyDog d=new BabyDog();
		d.sound();
		d.walk();
		
		// TODO Auto-generated method stub

	}

}
