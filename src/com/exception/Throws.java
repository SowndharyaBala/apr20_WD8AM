package com.exception;

import java.io.FileReader;
import java.io.IOException;

public class Throws {

	public static void main(String[] args) {
		
		FileDemo d = new FileDemo();
		try {
			d.readFile();
		}catch (IOException e) {
			System.out.println(e);
		}

	}

}

class FileDemo{
	
	void readFile() throws IOException {
		FileReader fr = new FileReader("java.txt");
		System.out.println("File opened");
	}
}
