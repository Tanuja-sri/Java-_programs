package com.java.inheritance;

public abstract class Abstractclass {
	
	protected int num1;
	protected int num2;
	
	Abstractclass()
	{
		num1=100;
		num2=200;
		System.out.println("Statements from abstract class constructor");
	}
	void display() // concrete class constructor
	{
		System.out.println("The value of num1 " +num1);
		System.out.println("The value of num2 " +num2);

	}
	abstract void addition(); // abstract method

}
