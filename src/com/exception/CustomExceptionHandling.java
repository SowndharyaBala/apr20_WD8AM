package com.exception;

public class CustomExceptionHandling {

	public static void main(String[] args) {
	
		Voting v = new Voting();
		try {
			v.checkAge(11);
		}catch(InvalidAgeException e) {
			System.out.println(e);
		}

	}

}

class Voting{
	
	void checkAge(int age) throws InvalidAgeException{
		
		if(age < 18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}else {
			System.out.println("eligible to vote");
		}
		
	}
}

class InvalidAgeException extends Exception{
	
	InvalidAgeException(String msg){
		super(msg);
	}
	
}
