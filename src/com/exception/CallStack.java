package com.exception;

public class CallStack {

	public static void main(String[] args) {
		methodA();

	}
	
	public static void methodA() {
		System.out.println("method A");
		methodB();
		
	}
	
	public static void methodB() {
		System.out.println("method B");
		
		try {
			methodC();
		}catch(NullPointerException e) {
			System.out.println(e);
		}
	}
	
	public static void methodC() {
		System.out.println("method C");
//		String s = null;
//		
//		try {
//			System.out.println(s.length());
//		}catch(NullPointerException ex) {
//			System.out.println(ex);
//		}
		
		String c = null;
		System.out.println(c.length());
		
	}

}
