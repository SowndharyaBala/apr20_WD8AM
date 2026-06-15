package com.control;

public class IfElse_Ladder {

	public static void main(String[] args) {
		
		
		int marks = 98;
		
		if((marks >= 90) && (marks <= 100)) {
			System.out.println("Grade A");
		}else if((marks >= 80) && (marks < 90)) {
			System.out.println("Grade B");
		}else if((marks >= 65) && (marks < 80)) {
			System.out.println("Grade C");
		}else if((marks >= 50) && (marks < 65)) {
			System.out.println("Grade D");
		}else if((marks >= 35) && (marks < 50)) {
			System.out.println("Grade E");
		}else {
			System.out.println("Grade F");
		}

	}

}
