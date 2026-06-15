package com.exception;

public class Exception_Ex1 {

	public static void main(String[] args) {
		
//		System.out.println("hi");
//		String s = null;
//		System.out.println(s.length());
//		System.out.println("bye");
		
		//handle exception
		
		System.out.println("hello");
		String s = "Java";
		try {
			System.out.println(s.length());
		}catch(NullPointerException e) {
			System.out.println(e);
		}finally {
			System.out.println("close the resource");
		}
		
		System.out.println("bye");

	}

}
