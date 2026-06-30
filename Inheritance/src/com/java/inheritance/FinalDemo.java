package com.java.inheritance;

public class FinalDemo {
    protected int a,b;
	FinalDemo()
	{
		a=100;
		b=200;
		System.out.println("Final super class constructor");
	}
	void display()
	{
		System.out.println("The value of a is"+a);
		System.out.println("The value of b is"+b);
	}
	 void addition()
	{
		System.out.println("The addition method from final class");

	}
	

}
