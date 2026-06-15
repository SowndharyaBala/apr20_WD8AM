package com.methods;

public class Static_Method {

	public static void main(String[] args) {
		
		Demo.show();
	}

}


class Demo{
	
	 String name;
	 static int age;
	
	public static void show() {
		 
		Demo d = new Demo();	
		System.out.println("static method " + d.name + age);
	}
}