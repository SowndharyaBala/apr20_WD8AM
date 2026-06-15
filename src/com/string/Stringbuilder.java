package com.string;

public class Stringbuilder {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("Java");
		System.out.println(sb);
		sb.append("script");
		System.out.println(sb);
		
		//String builder into String
		StringBuilder sbu = new StringBuilder("Good");
		System.out.println(sbu);
		String str = sbu.toString();
		System.out.println(str);
		
		//String into String builder
		String txt = "besant";
		System.out.println(txt);
		StringBuilder s = new StringBuilder(txt);
		System.out.println(s);
		
		//Stringbuilder into string buffer
		StringBuilder sb1 = new StringBuilder("Good morning");
		System.out.println(sb1);
		String st = sbu.toString();
		System.out.println(st);
		StringBuffer sbf = new StringBuffer(st);
		System.out.println(sbf);

	}

}
