package com.scanner;

import java.util.Scanner;

public class Scanner_Ex {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your age");
		byte age = s.nextByte();
        System.out.println(age);
        
		System.out.println("Enter your name");
		String name = s.nextLine();
		System.out.println(name);
		
		System.out.println("Enter your name");
		String name1 = s.next();
		System.out.println(name1);
        
        s.close();
	}

}
