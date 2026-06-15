package com.polymorphism;

public class Run_Time {

	public static void main(String[] args) {
		
		Dad d = new Dad();
		d.edu();
		
		Daughter da = new Daughter();
		da.edu();
		
		
//		Dad d1;
//		d1 = new Daughter();
		Dad d1 = new Daughter();
		d1.edu();

	}

}

class Dad {
	
	final double pie = 3.14;
	
	public void edu() {
		System.out.println("Doctor : " + pie);
	}
}

class Daughter extends Dad{
	
	@Override
	public void edu() {
		System.out.println("Engineer");
	}
}
