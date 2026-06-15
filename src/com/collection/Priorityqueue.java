package com.collection;

import java.util.PriorityQueue;

public class Priorityqueue {

	public static void main(String[] args) {
		
		PriorityQueue <Integer> pq = new PriorityQueue<>();
		pq.add(12);
		pq.add(45);
		pq.add(89);
		pq.add(56);
		pq.add(1);
		pq.add(145);
		
		System.out.println(pq);
		
		pq.remove(45);
		System.out.println(pq);
		
		pq.peek();
		System.out.println(pq);

	}

}

//smallest comes first(min heap)