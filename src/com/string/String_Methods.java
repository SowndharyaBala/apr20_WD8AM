package com.string;

public class String_Methods {

	public static void main(String[] args) {
		
		String greet = "Good mornIng Everyone ";
		
		//numbers == comparing values
		//string == comparing refernce
		//string => .equals
		System.out.println(greet);
		System.out.println(greet.toUpperCase());
		System.out.println(greet.toLowerCase());
		System.out.println(greet.repeat(2));
		System.out.println(greet.replace('o', 'p'));
		System.out.println(greet.trim());
		System.out.println(greet.length());
		System.out.println(greet.indexOf('o'));
		System.out.println(greet.lastIndexOf('o'));
		System.out.println(greet.charAt(8));
		System.out.println(greet.startsWith(" G"));
		System.out.println(greet.endsWith("e"));
		System.out.println(greet.contains("Ing E"));
		
		
		String s1 = "Good morning";
		String s3 = "Good morning";
		String s2 = "Good Morning"; 
		
		String obj1 = new String("Good Morning");
		String obj2 = new String("Good Morning");
		
//		System.out.println(s1.equals(s2));
//		System.out.println(s1.equalsIgnoreCase(s2));
//		System.out.println(s2.equalsIgnoreCase(obj1));
		System.out.println(s1 == s3);
		System.out.println(s1 == s2);
		System.out.println(s2 == obj1);
		System.out.println(obj2 == obj1);
		
//		0   => exactly same
//		>0  => first string > 2nd string
//		<0  => first string < 2nd string
		
		String fruit = "Apple";
		String fruits = "Apple";
		String fruit1 = "Banana";
		
		System.out.println(fruit.compareTo(fruits));
		System.out.println(fruit.compareTo(fruit1));
		System.out.println(fruit1.compareTo(fruit));    //66 -65 => 1
		
		String fname = "Sowndharya";
		String lname = "bala";
		String fullanme = fname + lname;
		System.out.println(fullanme);
		
		//new line
		System.out.println("Hello\njava");
		//Hello
		//java
		
		//tab space
		System.out.println("Id\tName\tSalary");
		
		//Double quote
		//Sowndharya is a "trainer"
		System.out.println("Sowndharya is a \"trainer\" ");
		
		//backslash
		//C:\Users\java\20apr
		System.out.println("c:\\Users\\Java\\20apr");
		
		//single quote
		System.out.println("Sowndharya is a 'trainer' ");
		
	
	}
	
}

//A=65;     65-66 => -1
//B=66
//a=97
