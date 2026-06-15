package com.multithreading;

public class Wait_Ex {

	public static void main(String[] args) throws Exception {
		
		Restaurant r = new Restaurant();
		
		CustomerThread customer = new CustomerThread(r);
		customer.start();
		
		ChefThread chef = new ChefThread(r);
		chef.start();
		
		Thread.sleep(1000);
		System.out.println("Customer thread state : " + customer.getState() );
		System.out.println("Chef thread state : " + chef.getState() );
		
		customer.join();
		chef.join();
		
		System.out.println("Customer thread state : " + customer.getState() );
		System.out.println("Chef thread state : " + chef.getState() );
	}

}

class Restaurant{
	
	boolean foodReady = false;
	
	public synchronized void customerEat() {
		System.out.println("customer ordered and waiting for food");
		
		while(foodReady == false) {
			
			try {
				wait();
			}catch(InterruptedException e) {
				System.out.println(e);
			}
		}
		
		System.out.println("customer started eating");
	}
	
	
	public synchronized void chefCook() {
		
		System.out.println("chef is preparing the food");
						
			try {
				Thread.sleep(3000);
			}catch(InterruptedException e) {
				System.out.println(e);
			}
			
			foodReady = true;
		
		System.out.println("Chef completed the cooking");
		
		notify();
	}
}

class CustomerThread extends Thread{
	
	Restaurant r;
	
	CustomerThread(Restaurant r){
		this.r = r;
	}
	
	public void run() {
		r.customerEat();
	}
}

class ChefThread extends Thread{
	
	Restaurant r;
	
	ChefThread(Restaurant r){
		this.r = r;
	}
	
	public void run() {
		r.chefCook();
	}
}

