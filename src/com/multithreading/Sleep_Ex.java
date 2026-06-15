package com.multithreading;

public class Sleep_Ex {

	public static void main(String[] args) {
		
		SleepThread st = new SleepThread();
		st.setName("Thread 1");
		st.start();
		
		SleepThread st1 = new SleepThread();
		st1.setName("Thread 2");
		st1.start();
	}

}

class SleepThread extends Thread{
	
	public void run() {
		for(int i = 1; i <=5 ; i++) {
			System.out.println(i + " " + getName());
			
			try {
				Thread.sleep(2000);
			}catch(InterruptedException e) {
				System.out.println(e);
			}
		}
	}
	
}
