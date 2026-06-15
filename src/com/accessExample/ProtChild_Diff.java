package com.accessExample;

import com.methods.Protected_Parent;

public class ProtChild_Diff extends Protected_Parent{

	public void childDiff() {
		System.out.println("child from different package");
		parent();
	}
}
