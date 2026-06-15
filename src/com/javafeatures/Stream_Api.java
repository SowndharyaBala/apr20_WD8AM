package com.javafeatures;

import java.util.Arrays;
import java.util.List;

public class Stream_Api {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(45,25,65,82,10,6,4);
		
		li.stream()
			.filter(n -> n%2 == 0)
			.sorted()
			.map(n -> n*3)
			.forEach(n -> System.out.println(n));
	}

}

//82, 10, 6, 4
//4, 6, 10, 82
//12, 18, 30, 246
//12
//18
//30
//246
