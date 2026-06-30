package com.java.inheritance;

public class ChildClass extends Parent {
	
	int e,f;
	ChildClass()
	{
		e=10;
		f=20;
		System.out.println("From sub class constructor");
	}
	void display()
	{
		System.out.println("The value of a is " +a);
		System.out.println("The value of b is " +b);
		System.out.println("The value of c is " +c);
		System.out.println("The value of d is " +d);
		System.out.println("The value of e is " +e);
		System.out.println("The value of f is "+f);
		
	}
	void sum()
	{
		int res = a+b+c+d+e+f;
		System.out.println("the sum is "+res);
	}

}
