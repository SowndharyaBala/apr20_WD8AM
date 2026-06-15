package com.control;

public class Switch {

	public static void main(String[] args) {
		
//		switch(expression) {
		
//		case value1:
//			code;
//			break;
//		case value2:
//			code;
//			break;
//		default :
//			code;
//			
//		}
		
		
		int day = 2;
		switch(day) {
		   case 1:
			   System.out.println("monday");
			   break;
		   case 2:
			   System.out.println("tuesday");
			   break;
		   case 3:
			   System.out.println("wednesday");
			   break;
		   case 4:
			   System.out.println("thursday");
			   break;
		   case 5:
			   System.out.println("friday");
			   break;
		   case 6:
			   System.out.println("saturday");
			   break;
		   case 7:
			   System.out.println("sunday");
			   break;
		   default:
			   System.out.println("please enter valid number");
		}

	}

}
