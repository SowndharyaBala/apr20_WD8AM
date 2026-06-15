package com.control;

import java.util.Scanner;

public class If_Else {

	public static void main(String[] args) {
		
		int marks = 7;
		
//		if(marks >= 35) {
//			System.out.println("Pass mark");
//		}
		
		
		
//		if(marks >= 35) {
//			System.out.println("Pass mark");
//		}
//		
//		else {
//			System.out.println("fail mark");
//		}
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your mark");
		
		int mark = s.nextInt();
		if(mark >= 35) {
			System.out.println("pass mark");
		}else {
			System.out.println("fail mark");
		}
		
		s.close();
		
	}

}
