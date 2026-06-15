package com.class_object;


public class Ex1 {

	public static void main(String[] args) {
		
		Bike javaBike = new Bike();
		System.out.println(javaBike.model = "R15");
		System.out.println(javaBike.tyre = 2);		
		javaBike.stopBike();
		
		Bike exBike = new Bike();	
		System.out.println(exBike.model = "bullet");
		System.out.println(exBike.tyre = 2);		
		exBike.stopBike();
		
	

	}

}


class Bike {
	
	String model = "Honda"; //variable initialization
	int tyre;                // variable declaration

	
	public void stopBike() {
		int a = 89;
		System.out.println("Applying the brke to stop the bike");
	}
}
