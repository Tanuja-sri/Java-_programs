package com.java.inheritance;

public class Generalmanager extends Employee {
	
	private int perks;
	
	Generalmanager()
	{
		perks=1000;
	}
	void calculateSalary()         // overridding method
	{
		super.calculateSalary();  // overridden method
		System.out.println(perks+basicsalary);
	}

}
