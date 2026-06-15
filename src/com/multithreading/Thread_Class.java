package com.multithreading;

public class Thread_Class {

	public static void main(String[] args) {
		
		MyThread t1 = new MyThread();
		//t1.setName("Thread A");
		t1.start();
		
		MyThread t2 = new MyThread();
		//t2.setName("Thread B");
		t2.start();
	}

}

class MyThread extends Thread{
	
	public void run() {
		System.out.println("The thread is running " + getName());
	}
	
}
