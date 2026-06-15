package com.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparator_Ex {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<>();
		list.add(new Employee(4, "Swetha" , 45000.00));
		list.add(new Employee(2, "Tanu" , 48000.00));
		list.add(new Employee(5, "Chithra" , 50000.00));
		list.add(new Employee(4, "Banu" , 30000.00));
		list.add(new Employee(4, "Radha" , 55000.00));
		
		Collections.sort(list, new NameComparator());
		
		for(Employee e : list) {
			System.out.println(e.id + " " + e.name + " " +  e.salary );
		}

	}

}

class Employee {
	
	int id;
	String name;
	double salary;
	
	Employee(int id, String n, double s){
		this.id = id;
		this.name =n;
		this.salary = s;
	}
}

class IdComparator implements Comparator<Employee>{
	
	public int compare(Employee e1, Employee e2) {
		return e1.id - e2.id;
	}
}

class NameComparator implements Comparator<Employee>{
	
	public int compare(Employee e1, Employee e2) {
		return e1.name.compareTo(e2.name);
	}
}

