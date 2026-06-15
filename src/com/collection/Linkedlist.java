package com.collection;

import java.util.LinkedList;
import java.util.List;

public class Linkedlist {

	public static void main(String[] args) {
	
		LinkedList<Integer> num = new LinkedList<>();
		num.add(12);
		num.add(45);
		num.add(78);
		num.add(10);
		num.addFirst(23);
		num.addLast(45);
		System.out.println(num);
		
		num.remove();
		System.out.println(num);
		
		num.remove(2);
		System.out.println(num);
		
		System.out.println(num.size());
		
		//contains
		//isempty
		//clear
		//iterator
		
		num.push(178);  //addFirst
		System.out.println(num);
		
		num.pop();//removeFirst
		System.out.println(num);
		
		num.poll();
//		System.out.println(num.poll());
		System.out.println(num);
		
		num.peek();  //retrives or write the head element, instead of removing
		System.out.println(num);

	}

}
