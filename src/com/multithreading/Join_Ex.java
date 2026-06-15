package com.multithreading;

public class Join_Ex {

	public static void main(String[] args) throws Exception {
		
		Payment p = new Payment();
		p.start();
		
		p.join();
		
		System.out.println("generating invoice");

	}

}

class Payment extends Thread{
	
	public void run() {
		System.out.println("payment is processing...");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			System.out.println(e);
		}
		
		System.out.println("payment completed");
	}
}


