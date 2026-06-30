package com.java.inheritance;

public class Finalsubclass extends FinalDemo {
	Finalsubclass()
	{
		a=10;
		b=20;
		System.out.println("This is Final subclass constructor");

	}
	void display()
	{
		int res = a+b;
		System.out.println(res);

	}

}
