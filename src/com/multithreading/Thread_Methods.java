package com.multithreading;

public class Thread_Methods {

	public static void main(String[] args) {
		
		MyThreads t1 = new MyThreads();
		t1.setName("Thread A");
		t1.setPriority(10);
		System.out.println(t1.getState());
		t1.start();
		System.out.println(t1.getState());
		
		MyThreads t2 = new MyThreads();
		t2.setName("Thread B");
		t2.setPriority(1);
		t2.start();
		
		MyThreads t3 = new MyThreads();
		t3.setName("Thread C");
		t3.setPriority(5);
		t3.start();


	}

}

class MyThreads extends Thread{
	
	public void run() {
		System.out.println("The thread is running " + currentThread() + " " + getPriority() + " " + isAlive() + " " + getState());
	}
	
}

//10 => highest 
//1 => lowest
//5 => normal
