package com.collection;

import java.util.*;


public class ArrayList_Ex {

	public static void main(String[] args) {
		
		
		//interfacetype<Datatype> name = new interfacetype<>();
		//List<String> Cities = new ArrayList<>();
		//Classtype<Datatype> name = new Classtype<>();
		//ArrayList<Datatype> name = new ArrayList<>();

		//Generics => type of data, type safety
		
		List<String> names = new ArrayList<>();  //Array object
		names.add("Vignesh");  //String object
	
		names.addFirst("Hema");	
		names.add("Sowmiya");
		names.add("Uma");
		names.addLast("Besant");
		names.add("Murugan");
		names.add(5,"thangam");
		System.out.println(names);
		
    //vignesh, ______,______,______, thangam	
		
		List<String> n = new ArrayList<>();
		n.add("Java");
		n.add("Balu");
		
		n.addAll(names);
		System.out.println(n);
		
		
		//remove
		n.removeAll(names);
		System.out.println(n);
		
		names.remove(1);
		System.out.println(names);
		
		names.removeLast();
		System.out.println(names);
		
		System.out.println(names.size());
		System.out.println(names.contains("Subam"));
		System.out.println(names.isEmpty());
		
//		names.clear();
//		System.out.println(names.isEmpty());
		
		System.out.println(names.get(0));
		//for loop
		for(int i = 0;i<names.size();i++) {
			System.out.println(names.get(i) + " index : " + i);
		}
		
	}

}
