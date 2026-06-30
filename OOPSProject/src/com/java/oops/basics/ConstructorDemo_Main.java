package com.java.oops.basics;

public class ConstructorDemo_Main {

	public static void main(String[] args) {
		ConstructorDemo c1 = new ConstructorDemo();  // object creation 
		c1.displayValues(); // calling instance
		
		ConstructorDemo c2 = new ConstructorDemo(56,89);
		c2.displayValues();  // calling instance method
		
		ConstructorDemo c3 = new ConstructorDemo(c2);  // calling copy constructor
		ConstructorDemo sysdemo3; // reference variable of a constructor class
		sysdemo3 = new ConstructorDemo(10,20);  // Assigning object to a reference variable
		sysdemo3.displayValues(); //call the method with reference variable
		

	}

}
