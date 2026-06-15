package com.inheritance;

public class Single {

	public static void main(String[] args) {
		
		Animal a = new Animal();
		a.eat();
		
		Dog d = new Dog();
		d.bark();
		d.eat();
		

	}

}

class Animal{
	
	int legs = 4;
	
	public void eat() {
		System.out.println("Animal is eating " + legs );
	}
}

class Dog extends Animal{
	
	String colour = "brown";
	
	public void bark() {
		System.out.println("dog is barking " + colour );
		
	}
	
//	public void eat() {
//		System.out.println("dog is eating");
//	}
}
