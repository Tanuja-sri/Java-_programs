package com.java.inheritance;

public class Employee {
	protected int empno;
	protected float basicsalary; // to call this we use constructor instead of methods , as the methods are called explicitly
    
	Employee()
	{
		empno=123;
		basicsalary=1234.56f;
		System.out.println("Statement from constructor ");
	}
	void calculateSalary()
	{
		System.out.println("The salary is "+basicsalary);
	}
}
