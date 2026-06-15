package com.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Directories {

	public static void main(String[] args) throws IOException {
		
//		File dir = new File("SampleFolder");		
		//only one folder
//		if(dir.mkdir()) {
//			System.out.println("folder created");
//		}else {
//			System.out.println("folder present");
//		}
		
		//multiple folders
		
//		File dir = new File("Folder1/Folder2/Folder3");		
//		if(dir.mkdirs()) {
//			System.out.println("folders created");
//		}else {
//			System.out.println("folders present");
//		}
		
//		File inside the folder and Write some content
		File folder = new File("Example");
		folder.mkdir();
		
		File f = new File(folder,"Ex.txt");
		FileWriter fw = new FileWriter(f);
		fw.write("HI");
		fw.close();
		System.out.println("successfully");
		
		
		System.out.println(folder.isDirectory());
		System.out.println(folder.isFile());
		System.out.println(f.exists());
		System.out.println(f.getName());
		System.out.println(f.getPath());
		System.out.println(f.getAbsolutePath());
		System.out.println(f.length());
		System.out.println(f.canWrite());
		
		//multiple files inside folder
		File fold = new File("D:\\Courses");
		fold.mkdir();
		
		//file names
		String names[] = {"Python.txt", "React.txt", "Java.txt"};
		
		//create files
		for(String name : names) {
			File file = new File(fold,name);
			if(file.createNewFile()) {
				System.out.println(name + " created");
			}else {
				System.out.println(name + " already exists");
			}
		}

	}

}
