package com.multithreading;

public class Runnable_Interface {

	public static void main(String[] args) {
		
		ExThread e1 = new ExThread();
		Thread t1 = new Thread(e1);
		t1.start();
		
		ExThread e2 = new ExThread();
		Thread t2 = new Thread(e2);
		t2.start();
		

	}

}

class ExThread implements Runnable{
	
	public void run() {
		System.out.println("the thread is running "  );
	}
}
