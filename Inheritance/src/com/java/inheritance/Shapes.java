package com.java.inheritance;

public abstract class Shapes {
	protected int length;
	protected int breadth;
	
	Shapes()
	{
		int length = 21;
		int breadth = 10;
		System.out.println("Statements from abstract class constructor ");
	}
	void display()
	{
		System.out.println("length "+length);
		System.out.println("breadth "+breadth);
	}
	abstract void area();
    abstract void perimeter();
}


