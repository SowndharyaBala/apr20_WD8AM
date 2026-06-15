package com.abstraction;

public class Interface {

	public static void main(String[] args) {
		
		Dog d = new Dog();
		d.sound();

	}

}

interface Animal{
	
	void sound();  //abstract method
	
//	static void eat() {
//		
//	}
//	
//	default void run() {
//		
//	}
}

class Dog implements Animal{
	
	public void sound() {
		System.out.println("dog barks");
	}
}
