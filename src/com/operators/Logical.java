package com.operators;

public class Logical {

	public static void main(String[] args) {
		
		int a = 5;
		int b = 89;
		
		
		//&&
		System.out.println((a > 4) && (b < 100));   //true && true   => true
		System.out.println((a < 4) && (b > 100));   //false && false  => false
		System.out.println((a > 4) && (b < a));     //true && false => false
		System.out.println((a < 4) && (b > a));     //false && true => false
		
		
		//OR (||)
		System.out.println((a > 4) || (b < 100));   //true && true   => true
		System.out.println((a < 4) || (b > 100));   //false && false  => false
		System.out.println((a > 4) || (b < a));     //true && false => true
		System.out.println((a < 4) || (b > a));     //false && true => true
		
		
		System.out.println(!(a < 4));
		

	}

}
