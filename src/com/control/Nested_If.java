package com.control;

public class Nested_If {

	public static void main(String[] args) {
		
		int age = 6;
		
		if(age >= 18) {
			System.out.println("eligibile to vote");
			
			if(age >= 55) {
				System.out.println("senior citizen");
			}else {
				System.out.println("not a senior ");
			}
		}
		
		else {
			System.out.println("not eligible to vote");
		}

	}

}
