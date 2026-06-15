package com.collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class Hashmap {

	public static void main(String[] args) {
		
		LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
		map.put(2, "Raja");
		map.put(5, "Radha");
		map.put(1, "Raja");
		map.put(2, "Anitha");
		map.put(4, "Raja");
		map.put(3, "Ramesh");
		System.out.println(map);
		
		System.out.println(map.get(5));
		System.out.println(map.remove(4 , "Raja"));
		System.out.println(map);
		map.replace(1, "Java");
		System.out.println(map);
		System.out.println(map.containsKey(4));
		System.out.println(map.containsValue("Radha"));
		
		for(Map.Entry<Integer, String> entry : map.entrySet() ) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
		
		for(Integer key : map.keySet()) {
			System.out.println(key);
		}
		
		for(String value : map.values()) {
			System.out.println(value);
		}

	}

}


