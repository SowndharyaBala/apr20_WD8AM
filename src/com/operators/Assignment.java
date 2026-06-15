package com.operators;

public class Assignment {

	public static void main(String[] args) {
		
		byte s = 90;
		System.out.println(s);
		
		int num = 10;
	   // num = num + 5; //num = 10 + 5 //num=15
	    num += 5;
	    System.out.println(num);
	    
	    int num1 = 67;
	    num1 -= 7;
	    System.out.println(num1);  //60
	    
	    num1 *= 2;   // num1 = 60 *2 = 120
	    System.out.println(num1);   //120
	    
	    num1 /=7 ;   //120 / 7  => 17
	    System.out.println(num1);  //17
	    
	    num1 %= 6;
	    System.out.println(num1);
	    

	}

}
