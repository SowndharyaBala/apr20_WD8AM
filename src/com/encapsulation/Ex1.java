package com.encapsulation;

public class Ex1 {

	public static void main(String[] args) {
		
		Person p = new Person();
//		p.name = "Sowndharya";
//		p.age = 15;
		p.setAge(10);
		p.setName("Sow");
		
		System.out.println(p.getAge());
		System.out.println(p.getName());
		
		
	}

}

class Person{
	
	private String name ;
	private int age;
	
	public void show() {
		System.out.println(name + " : " + age);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	
}
