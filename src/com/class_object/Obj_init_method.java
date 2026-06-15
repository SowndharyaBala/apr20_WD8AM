package com.class_object;

public class Obj_init_method {

	public static void main(String[] args) {
		
		Vegetables tomato =  new Vegetables();
		tomato.display("Tomato", 20);
		
		Vegetables potato =  new Vegetables();
		potato.display("Potato", 30);
		

	}

}

class Vegetables{
	
	String name;
	double price;
	
	public void display(String name, double price) {
		System.out.println("The name of the vegie is " + name + " and the price is " + price);
	}
}
