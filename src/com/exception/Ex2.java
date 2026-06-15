package com.exception;

import java.util.Scanner;

public class Ex2 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the numerator");
		int num = s.nextInt();
		
		System.out.println("Enter the denominator");
		int den = s.nextInt();
		
		
		try {
			int result = num/den;
			System.out.println(result);
		}catch(ArithmeticException ex) {
			System.out.println(ex);
		}catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("ended");
		

	}

}


//ArrayIndexOutOfBoundsException