package com.collection;

import java.util.HashSet;

public class Hashset {

	public static void main(String[] args) {
		
		HashSet<Integer> hash = new HashSet<>();
		hash.add(15);
		hash.add(45);
		hash.add(23);
		hash.add(23);
		System.out.println(hash);
			
		hash.remove(45);
		System.out.println(hash);
		
		HashSet<Integer> hash1 = new HashSet<>();
		hash1.add(25);
		hash1.add(40);
		hash1.add(23);
		System.out.println(hash);
		
		hash.retainAll(hash1);
		System.out.println(hash);
		
		System.out.println(hash.equals(hash1));

	}

}
