package com.java.inheritance;

public class Parent extends Grandparent {
	
	int c,d;
	Parent() 
	{
		c=100;
		d=200;
	}
	void display() {
		System.out.println("C value is"+c);
		System.out.println("D value is"+d);

		
	}

}
