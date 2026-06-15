package com.methods;

public class Public_Keyword {

	public static void main(String[] args) {
		
		Car c1 = new Car();
		c1.show();
	}

}

class Car{
	
	String name ;
	
	public void show() {
		System.out.println(name);
	}
	
}
