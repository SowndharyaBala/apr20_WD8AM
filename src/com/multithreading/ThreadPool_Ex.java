package com.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPool_Ex {

	public static void main(String[] args) {
		
		//ExecutorService service = Executors.newFixedThreadPool(4);
		//ExecutorService service = Executors.newSingleThreadExecutor();
		ExecutorService service = Executors.newCachedThreadPool();
		
		
		for(int i = 1; i<= 6; i++) {
			service.execute(new Task());
		}
		
		service.shutdown();

	}

}

class Task implements Runnable{
	
	public void run() {
		System.out.println(Thread.currentThread().getName() + " executing task");
	}
}
