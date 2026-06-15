package com.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comparable_Ex {

	public static void main(String[] args) {
		
		List<Empl> list = new ArrayList<>();
		list.add(new Empl(4, "Swetha" , 45000.00));
		list.add(new Empl(2, "Tanu" , 48000.00));
		list.add(new Empl(5, "Chithra" , 50000.00));
		list.add(new Empl(1, "Banu" , 30000.00));
		list.add(new Empl(3, "Radha" , 55000.00));
		
	   Collections.sort(list);
		
		for(Empl e : list) {
			System.out.println(e.id + " " + e.name + " " +  e.salary );
		}

	}

}



class Empl implements Comparable<Empl>{
	
	int id;
	String name;
	double salary;
	
	Empl(int id, String n, double s){
		this.id = id;
		this.name =n;
		this.salary = s;
		
	}
	
	public int compareTo(Empl e) {
//		return this.id - e.id;
//		return this.name.compareTo(e.name);
		return Double.compare(this.salary, e.salary);
	}
}