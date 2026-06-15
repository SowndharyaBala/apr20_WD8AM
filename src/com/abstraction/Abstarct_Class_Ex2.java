package com.abstraction;

public class Abstarct_Class_Ex2 {

	public static void main(String[] args) {
		
		TV t = new TV();
		t.turnOn();
		t.display();
		t.show();
		
		Electronics e = new TV();
		e.turnOn();

	}

}

abstract class Electronics{
	
	abstract void turnOn();
	
	void display() {
		System.out.println("i am an electronic device");
	}
}


class TV extends Electronics{
	
	 void turnOn() {
		 System.out.println("tv turned on ");
	 }
	 
	 void show() {
		 System.out.println("hi");
	 }
}