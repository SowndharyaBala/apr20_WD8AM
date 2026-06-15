package com.variable;

public class Static_Variable {

	static int d = 67;
	
	public static void main(String[] args) {
		
		System.out.println(Cars.noBrake);
		
		Cars car1 = new Cars();
		car1.sideMirror = 4;
		car1.show();
		
		Cars car2 = new Cars();	
		car2.show();
	}

}

class Cars{
	
	static int sideMirror = 2;
	static int noBrake ;
	
	public void show() {
		System.out.println("it is displaying details of the car " + sideMirror + " " + noBrake);
	}
	
	
	
}
