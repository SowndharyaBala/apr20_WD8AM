package com.methods;

public class ProtectedChild_Same extends Protected_Parent {
	
	public void childSame() {
		System.out.println("Child class from same package");
		parent();
	}

}


//public > protected > default > private
