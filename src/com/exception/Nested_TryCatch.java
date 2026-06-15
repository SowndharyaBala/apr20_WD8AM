package com.exception;

public class Nested_TryCatch {

	public static void main(String[] args) {
		
		String s = null;
		int a= 6; int b = 0;
		
//		try {			
//			int c = a/b;
//			System.out.println(s.length());
//		}catch(NullPointerException e) {
//			System.out.println(e);
//		}catch(ArithmeticException ex) {
//			System.out.println(ex);
//		}
		
		
		try {
			System.out.println("outer try block");
			
			try {
				int c = 6/0;
			}catch(ArithmeticException e) {
				System.out.println(e);
			}
			
			try {
				System.out.println(s.length());
			}catch(NullPointerException ex) {
				System.out.println(ex);
			}
			
		}catch(Exception e) {
			System.out.println("outer catch block " + e);
		}

	}

}
