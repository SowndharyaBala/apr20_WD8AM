package com.collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Iterator_Ex {

	public static void main(String[] args) {
		
		ArrayList<String>fruits = new ArrayList<>();
		fruits.add("apple");
		fruits.add("citrus");
		fruits.add("banana");
		System.out.println(fruits);
		
		Iterator<String> itr = fruits.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
				
		

	}

}
