package com.inheritance;

public class Multilevel {

	public static void main(String[] args) {
		
		Company C = new Company();
		C.companyName();
		
		Department d = new Department();
		d.deptName();
		d.companyName();
		
		Team T = new Team();
		T.teamName();
		T.deptName();
		T.companyName();
	}

}


class Company{
	
	void companyName() {
		System.out.println("Company : Abc ");
	}
}

class Department extends Company{
	
	void deptName() {
		System.out.println("Department : IT ");
	}
}

class Team extends Department{
	
	void teamName() {
		System.out.println("Team : Backend team");
	}
}
