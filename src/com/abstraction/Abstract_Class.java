package com.abstraction;

public class Abstract_Class {

	public static void main(String[] args) {
		
		SavingsAccounts s1 = new SavingsAccounts(012345,1000);
		s1.deposit(2000);
		s1.calculateInterest();

	}

}

abstract class BankAccount{
	
	int accountNo;
	double balance;
	
	BankAccount(int accountNo, double balance){
		this.accountNo = accountNo;
		this.balance = balance;
	}
	
	//abstract method
	abstract void calculateInterest();
	
	
	//concrete or normal method
	
	void deposit(double amount) {
		
		balance += amount;
		System.out.println("Deposited : " + amount + " balance : " + balance);
	}
}

class SavingsAccounts extends BankAccount{
	
	SavingsAccounts(int accountNo, double balance){
		
		super(accountNo, balance);
	}
	
	void calculateInterest() {
		double interest = balance * 0.04;
		System.out.println("Interest : " + interest + " balance : " + balance);
	} 
	
	
	
}
