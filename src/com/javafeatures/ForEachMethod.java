package com.javafeatures;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ForEachMethod {

	public static void main(String[] args) {
		
		//foreach method accept the obj of consumer interafce
		List<Integer> list = Arrays.asList(12,56,36,90);
		
		
	
//		Consumer<Integer> con = new Consumer<Integer>() {
//			public void accept(Integer n) {
//				System.out.println(n);
//			}
//		};
		
		//Consumer<Integer> con = n -> System.out.println(n);
			
		
		//list.forEach(con);
				
		
		list.forEach(p -> System.out.println(p));
		

	}

}
