package com.methods;

import com.accessExample.ProtChild_Diff;

public class Protected_Main {

	public static void main(String[] args) {
		
		Protected_Parent p = new Protected_Parent();
		p.parent();
		
		ProtectedChild_Same pcs = new ProtectedChild_Same();
		pcs.childSame();
		
		ProtChild_Diff pcd = new ProtChild_Diff();
		pcd.childDiff();

	}

}
