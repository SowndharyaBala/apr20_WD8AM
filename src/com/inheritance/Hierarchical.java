package com.inheritance;

public class Hierarchical {

	public static void main(String[] args) {
		

		Animals a = new Animals();
		a.run();
		
		Dogs d = new Dogs();
		d.eat();
		d.run();
		
		Cats c = new Cats();
		c.drink();
		c.run();
	}

}

class Animals{
	
	public void run() {
		System.out.println("Animal is running");
	}
}

class Dogs extends Animals{
	
	public void eat() {
		System.out.println("dog is eating a bone");
	}
}

class Cats extends Animals{
	public void drink() {
		System.out.println("Cat is drinking the milk");
	}
}
