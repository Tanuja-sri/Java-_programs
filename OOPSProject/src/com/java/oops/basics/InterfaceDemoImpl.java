package com.java.oops.basics;

public class InterfaceDemoImpl implements InterfaceDemo {
	InterfaceDemoImpl()
	{
		System.out.println("This is Interface Impl class constructor");
		}
	public void display()
	{
		System.out.println("This value of a is "+a);
		System.out.println("This value of b is "+b);
	}
	public void addition()
	{
		int res =a+b;
		System.out.println("This res value  is "+res);

	}

}
