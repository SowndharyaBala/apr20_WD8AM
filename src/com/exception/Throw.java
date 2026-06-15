package com.exception;

public class Throw {

	public static void main(String[] args) {
		
		ATM atm =  new ATM();
		atm.withdraw(5000, 10000);

	}

}

class ATM{
	
	public void withdraw(int balance, int withdrawamount) {
		
		if(withdrawamount > balance) {
			throw new ArithmeticException("Insufficient balance to withdraw the money");
		}else {
			System.out.println("Successful");
		}
	}
}
