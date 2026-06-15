package com.methods;

public class Instance_Method {

	public static void main(String[] args) {
		
		
		Ex.show();

	}

}

class Ex{
	
	static int age;
	String name;
	
	public void dis() {
		System.out.println("instance method " +  age + " " + name);
	}
	
	
	public static void show() {
		
		System.out.println("hi");
		Ex e1 =  new Ex();
		e1.dis();
		
		System.out.println("sttaic method in the same class");
	}
}


//static method => instance  (directly)
//instance method => static   (create an object)
//instance method => instance  (normally)
//static method => static  (normally)
