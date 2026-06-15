package com.class_object;

public class NoArg_Constructor {

	public static void main(String[] args) {
		
		Flower Rose = new Flower();		
		Rose.display();
		
		Flower Lily = new Flower();		
		Lily.display();

	}

}

class Flower{
	
	String flowerName ;
	static boolean isBeautiful = true;
	
	Flower( ){
		flowerName = "Unknown";
		isBeautiful = false;
	}
	
	
	public void display() {
		System.out.println(flowerName + " " + isBeautiful);
	}
}
