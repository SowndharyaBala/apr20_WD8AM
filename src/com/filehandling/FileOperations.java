package com.filehandling;

import java.io.*;
import java.util.Scanner;


public class FileOperations {

	public static void main(String[] args) throws IOException {
		
		File f = new File("Java.txt");
		
	//	at specific location
	//	File f = new File("D:\\JavaFiles\\demo.txt");
		
		
		//creation
//		try {
//			if(f.createNewFile()) {
//				System.out.println("file is not found, so its created");
//			}else {
//				System.out.println("file exists already");
//			}
//		}catch(IOException e) {
//			System.out.println(e);
//		}
		
		
		//Write
//		try {
//			FileWriter fw = new FileWriter("Java.txt");
//			fw.write('A');
//			fw.append("\nSowndharya");
//			fw.append((char) 100);
//			fw.close();
//			System.out.println("file written");
//		} catch (IOException e) {
//			System.out.println(e);
//		}
		
		//BufferedWriter
//		try {
//		BufferedWriter bw = new BufferedWriter(new FileWriter("Java.txt"));
//		bw.write("Java");
//		bw.newLine();
//		bw.append("Welcome");
//		bw.write(100);
//		bw.close();
//		System.out.println("file written");
//	} catch (IOException e) {
//		System.out.println(e);
//	}
		
		//Filereader
//		FileReader fr = new FileReader("Java.txt");
//		int character;
//		while((character = fr.read()) != -1) {
//			System.out.println((char)character);
//		}
//		
//		fr.close();
//		System.out.println("file read successfully");
		
		//bufferedReader
//		BufferedReader br = new BufferedReader(new FileReader("Java.txt"));
//		String line;
//		while((line = br.readLine()) != null) {
//			System.out.println(line);
//		}
//		
//		br.close();
//		System.out.println("file read successfully");
		
		
		//delete
		if(f.delete()) {
			System.out.println("file deleted successfully");
		}else {
			System.out.println("file not found");
		}
		
		//printwriter with table
//		PrintWriter pw = new PrintWriter("java.csv");
//		pw.println("id, name , marks");
//		pw.println("1, Arun , 56");	
//		pw.close();
		
		//Scanner
//		Scanner sc = new Scanner(f);
//		while(sc.hasNextLine()) {
//			String output = sc.nextLine();
//			System.out.println(output);
//		}
	}

}
