package com.collection;

import java.util.TreeSet;

public class Treeset {

	public static void main(String[] args) {
		
		TreeSet<Integer> marks = new TreeSet<>();
		marks.add(45);
		marks.add(15);
		marks.add(30);
		marks.add(28);
		marks.add(96);
		marks.add(78);
		marks.add(100);
		marks.add(45);
		System.out.println(marks);
		
		//remove
		//contains
		//size
		//isEmpty
		//clear
		//addAll
		//removeAll
		
		//sortedset
		System.out.println(marks.first());   //smallest 
		System.out.println(marks.last());     //largest
		System.out.println(marks.subSet(28 , 96));
		System.out.println(marks.headSet(45));   //elements are less than given elem
		System.out.println(marks.tailSet(45));   //elements are greater than given elem or equal to given element
		
		
		//NavigableSet
		System.out.println(marks.higher(30));   // greater than given elemnt
		System.out.println(marks.lower(30));    //smaller than given element
		System.out.println(marks.floor(78));    // given elemnt or smaller
		System.out.println(marks.floor(75));    // given elemnt or smaller
		System.out.println(marks.ceiling(78));
		System.out.println(marks.ceiling(80));
		System.out.println(marks.descendingSet());
	}

}
