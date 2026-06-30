package com.java.inheritance;

public class Abstract_Main {

	public static void main(String[] args) {
		
		Abstract_subclass a1=new Abstract_subclass();
		a1.display();
		a1.addition();
		Abstractclass ab1; // abstract class reference ab1=null
		Abstractclass ab2 = new Abstract_subclass();   // new Abstract_subclass();		
		// assigning a subclass object to super class reference variable
		ab2.display();  // superclass variables can be called directly
		ab2.addition(); // super class variables directly called
		a1.show(); //  it's a variable of subclass not possible to call
	

	}

}
