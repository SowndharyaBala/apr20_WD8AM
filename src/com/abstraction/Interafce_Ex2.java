package com.abstraction;

public class Interafce_Ex2 {

	public static void main(String[] args) {
		
		Examples e1 = new Examples();
		e1.scan();
		e1.print();
	}

}

interface Scanner{
	
	void scan();
}

interface Printer{
	void print();
	
}

interface Bird extends Scanner{
	
}

class Examples implements Scanner, Printer{
	
	public void scan() {
		System.out.println("Scanner");
	}
	
	public void print() {
		System.out.println("printer");
	}
}
