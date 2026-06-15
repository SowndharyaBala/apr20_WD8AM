package com.multithreading;

public class Interrupt_Ex {

	public static void main(String[] args) {
		
		InterruptThread t1 = new InterruptThread();
		t1.start();
		
		t1.interrupt();

	}

}

class InterruptThread extends Thread{
	
	public void run() {
		for(int i = 3; i <=7 ; i++) {
			System.out.println("Interrupt status : " + Thread.currentThread().isInterrupted());
			System.out.println("Child thread : " + i);
			
			try {
				Thread.sleep(2500);
			}catch(InterruptedException e) {
				System.out.println(e + " child thread has been interrupted");
			}
		}
	}
}
