package com.polymorphism;

public class Compile_Time {

	public static void main(String[] args) {
		
		Mathematics m1 = new Mathematics();
		System.out.println(m1.add(20.3, 20.3));
		System.out.println(m1.add(4,5,6));
		System.out.println(m1.add(4,6));
		System.out.println(m1.add(14,6));
		
		Human h = new Human();
		h.display(14, "kavi");
		h.display("Arun", 20);
	}

}

class Mathematics{
	
	public int add(int a, int b) {
		return a + b;
	}
	
	
	public int add(int a, int b, int c) {
		return a + b + c;
	}
	
	public float add(float a, float b) {
		return a - b;
	}
	
	public double add(double a, double b) {
		return a + b;
	}
}




class Human{
	
	String name;
	int age;
	
	public void display(String n, int a) {
		System.out.println(name + " : " + age );
	}
	
	public void display(int a, String n) {
		System.out.println(age + " : " + name );
	}
}
