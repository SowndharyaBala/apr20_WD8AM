package com.class_object;

public class Default_Constructor {

	public static void main(String[] args) {
		
		Flowers Rose = new Flowers();
	
		Rose.display();

	}

}


class Flowers{
	
	String flowerName ;
	static boolean isBeautiful = true;
	
	public void display() {
		System.out.println(flowerName + " " + isBeautiful);
	}
}