package com.arrays;

import java.util.Arrays;

public class Array_Methods {

	public static void main(String[] args) {
		
		String fruits[] = new String[4];
		fruits[0] = "Apple";
		fruits[1] = "Banana";
		fruits[3] = "Mango";
		System.out.println(Arrays.toString(fruits));
		
		fruits[0] = "Watermelon";
		System.out.println(Arrays.toString(fruits));
		
		
		//sort method
		String cities[] = {"Bombay" , "bombay", "Bangalore" , "Hyderabad", "Delhi" , "Chennai" ,"Pune"};
		Arrays.sort(cities);
		System.out.println(Arrays.toString(cities));
		
		int num[] = {23, 8, 9, 67, 5, 12, 1};
		Arrays.sort(num);
		System.out.println(Arrays.toString(num));
		
		for(int i = 0; i<num.length; i++ ) {
			for(int j = i+1; j<num.length ; j++) {
				
				if(num[i] > num[j]) {
					int temp = num[i];
					num[i] = num[j];
					num[j] = temp;
					
				}
			}
		}
		
		
		//binary search
		int [] marks = {34, 89, 45, 87, 100, 65, 56};
		Arrays.sort(marks);
		System.out.println(Arrays.toString(marks));
		int index = Arrays.binarySearch(marks, 5);
		System.out.println(index);
		if(index >= 0) {
			System.out.println("Element found");
		}else {
			System.out.println("element not found");
		}
		
		
		
		//equals
		int arr1[] = {2, 4, 6, 8,10, 56, 78, 45, 66, 77, 12};
		int arr2[] = {2, 4, 8, 6};
		System.out.println(Arrays.equals(arr1, arr2));
		
		//fill
		int arr[] = new int [5];
		Arrays.fill(arr, 45);
		System.out.println(Arrays.toString(arr));
		
		
		//copyOf
		int arr3[] = Arrays.copyOf(arr1, 6);
		System.out.println(Arrays.toString(arr3));
		
		
		//copyOfRange
		int arr4[] = Arrays.copyOfRange(arr1, 2, 7);
		System.out.println(Arrays.toString(arr4));
		
		
		//traditional for loop
		for(int i = 0; i < arr1.length ; i++) {
			System.out.println("Values : " + arr1[i] + " index : " + i);
		}
		
		//forEach loop or enhanced loop
		for(int a : arr1) {
			System.out.println(a);
		}
		
		
//23 > 8   =>      8   23	
//23 > 9  >        9   23
//8 < 9   =>       8   9
	}

}
