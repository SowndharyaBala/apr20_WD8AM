package com.accessExample;

import com.methods.Def_Parent;

public class DefChild_Diff extends Def_Parent {
	
	public void diffChild() {
		System.out.println("Default child differnt package");
		parent();
	}

}
