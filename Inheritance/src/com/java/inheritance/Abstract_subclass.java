package com.java.inheritance;

public class Abstract_subclass extends Abstractclass {
	
	Abstract_subclass()
	{
		System.out.println("This is a subclass constructor");
	}

	@Override
	void addition() {
		int res=num1+num2;
		System.out.println(res);
	

	}
	void show()
	{
		System.out.println("show method from subclass");

	}

	

	}


