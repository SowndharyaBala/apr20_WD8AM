package com.methods;

public class Private_Keyword {

	public static void main(String[] args) {
		
		A a = new A();
		//a.show();

	}

}

class A{
	
	private void show() {
		System.out.println("private method");
	}
	
	public void display() {
		show();
	}
}
