package com.variable;

public class Instance_Variable {
	
	int ins = 90;

	public static void main(String[] args) {
		
		Car A = new Car();
		A.tyres = 4;
		A.colour = "black";
		System.out.println(A.tyres);  //4
		System.out.println(A.colour); //black
		
		
		Car B = new Car();
		
		System.out.println(B.tyres);  //0
		System.out.println(B.colour); //red

	}

}

class Car{
	
	int tyres ;
	String colour = "red" ;
	
//	public  void display() {
//		System.out.println(tyres + " " + colour);
//	}
}
