package com.class_object;

public class Parameterized_Constructor {

	public static void main(String[] args) {
		
		Flowerss Rose = new Flowerss("Rose" , true);
		Rose.display();
		
		Flowerss Lily = new Flowerss("Lily" , false);	
		Lily.display();			
	}
}

class Flowerss{
	
    String flowerName ;
	boolean isBeautiful = true;
	
	 
	Flowerss( String name , boolean beautiful ){
		
		this.flowerName = name;
		this.isBeautiful = beautiful;
	}
	
	//this => current class
	
	public void display() {
		System.out.println(flowerName + " " + isBeautiful);
	}
}
