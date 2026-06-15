package com.arrays;

import java.util.Arrays;

public class Single_Dime {

	public static void main(String[] args) {
		
		//String names[];
		//String []names;
		
		String[] names = {"Saravana", "Impana", "Saroj" , "Sow"};
		System.out.println(Arrays.toString(names));
		System.out.println(names[3]);
		System.out.println(names.length);
		
		int nums[] = {2,5, 89, 78};
		System.out.println(Arrays.toString(nums));
		
		//2nd method
		int age[] = new int[5];   
		age[0] = 7;
		age[2] = 8;
		age[1] = 9;
		age[3] = 6;
		age[4] = 10;

		
		System.out.println(Arrays.toString(age));
		
		//System.out.println("hi");
		
	//index < length	
		
	}

}
