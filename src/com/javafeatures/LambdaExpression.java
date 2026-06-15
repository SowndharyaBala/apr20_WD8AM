package com.javafeatures;

public class LambdaExpression {

	public static void main(String[] args) {
		
		//without using lambda expression
		Greeting g = new Hi();
		g.sayHi();
		
		Greeting greet = () -> System.out.println("hi");
		greet.sayHi();
		
		multiply m = a -> a * 5;
		System.out.println(m.mul(5.3));
		
		
	}

}

@FunctionalInterface
interface Greeting{
	
	void sayHi();
	
}

class Hi implements Greeting{
	
	public void sayHi() {
		System.out.println("Hi");
	}
}

interface multiply{
	
	double mul(double a);
}
