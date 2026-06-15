package com.string;

public class String_Ex {

	public static void main(String[] args) {
		
		//String s1 = "Java";   //=> STring literal, string constant pool(scp)
		
		String s2 = new String("python");
		
		//System.out.println(s1);
		System.out.println(s2);
		
		
		String s = "Java";
		System.out.println(s);
		s.concat("script");    
		System.out.println(s);
		
		
		String output = s.concat("script");
		System.out.println(output);
		s=s.concat("Script");
		System.out.println(s);
		s=s.concat("good");
		System.out.println(s);
		
		
	}

}
