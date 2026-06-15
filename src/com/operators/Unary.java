package com.operators;

public class Unary {

	public static void main(String[] args) {
		
		int a = 7;
		
		System.out.println(a);
		System.out.println(++a);   //+1 + 7 =>8
		System.out.println(a);
		System.out.println(a++);  //8(printed)  // 8 +1 => 9(java memory)
		System.out.println(a);
		
		int b = 6;
		System.out.println(b);
		System.out.println(b--);  //6(printed)   //6-1 = 5(java memory)
		System.out.println(b);
		System.out.println(--b);  //5 -1 =>4
		System.out.println(b);  

	}

}
