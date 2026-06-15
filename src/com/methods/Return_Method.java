package com.methods;

public class Return_Method {
	
	public static void main(String[] args) {
		
		Calc c1 = new Calc();
		int result = c1.add(4,5);
		System.out.println(result);

	}
}

class Calc{
	
	public int add(int a, int b) {
		return a + b;
	}
}
