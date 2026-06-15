package com.multithreading;

public class Daemon_Ex {

	public static void main(String[] args) {
		
		DaemonThread dt = new DaemonThread();
		dt.setDaemon(true);
		dt.start();
		
		System.out.println("main thread is starting");
		
		try {
			Thread.sleep(3000);
		}catch(InterruptedException e) {
			System.out.println(e);
		}
		
		System.out.println("main thread finished the execution");
		

	}

}

class DaemonThread extends Thread{
	
	public void run() {
		while(isDaemon() == true) {
			System.out.println("Daemon thread is running " + isDaemon());
			
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				System.out.println(e);
			}
		}
	}
}
