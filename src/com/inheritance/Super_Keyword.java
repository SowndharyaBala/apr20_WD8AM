package com.inheritance;

public class Super_Keyword {

	public static void main(String[] args) {
		
		Birds b = new Birds();
		b.fly();
		
		Parrot p = new Parrot();
		p.parrotFly();

	}

}

class Birds{
	
	int wings = 2;
	String food = "nuts";
	
	Birds(){
		System.out.println("Bird class constructor called");
	}
	
	public void fly() {
		System.out.println("Birds flying " + wings + " " + food);
	}
}

class Parrot extends Birds{
	
	String colour = "Green";
	String food = "fruits";
	
	Parrot(){
		super();
		System.out.println("Parrot class constructor called");
	}
	
	
	public void parrotFly() {
		System.out.println("Parrot is flying " + this.food + " " + super.food + " " +  colour + " " + wings);
		super.fly();
	}
}

//super => parent class
//this => current class
