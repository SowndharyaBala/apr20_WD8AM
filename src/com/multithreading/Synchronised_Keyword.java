package com.multithreading;

public class Synchronised_Keyword {

	public static void main(String[] args) {
		
		Bank b  = new Bank();
		
		Persons p1 = new Persons(b);
		Persons p2 = new Persons(b);
		
		p1.setName("Kavitha");
		p2.setName("Raja");
		
		p1.start();
		p2.start();
		

	}

}

class Bank{
	
	int balance = 1000;
	
	public  void withdraw(int amount) {
		if(balance > amount) {
			System.out.println(Thread.currentThread().getName() + " withdrawing");
			balance = balance-amount;
			System.out.println("Remaining balance : " + balance);
		}else {
			System.out.println(Thread.currentThread().getName() + " insufficient balance");
		}
	}
}


class Persons extends Thread{
	
	Bank b;
	
	Persons(Bank b){
		this.b = b;
	}
	
	public void run() {
		b.withdraw(800);
	}
	
}