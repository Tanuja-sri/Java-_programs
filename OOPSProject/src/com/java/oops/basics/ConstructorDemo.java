package com.java.oops.basics;

public class ConstructorDemo {
	
	private int num1; // instance varaiables
	private int num2;
	
	ConstructorDemo()    // non parameterized constructor
	{
		num1=100;
		num2=200;
	System.out.println("statement from non parameterized constructor");
	}
	


 ConstructorDemo(int num1 ,int num2)
{
	 this(); // calling private(within class) non parameterized constructor
	this.num1=num1; // to differentiate instance variables and arguments
	this.num2=num2;
}
ConstructorDemo(ConstructorDemo c1)     // copy constructor
{
	num1=c1.num1;
	num2=c1.num2;
	System.out.println("statement from copy constructor");

}


 void displayValues()
{
	 this.add(); // calling private method
	System.out.println("The value of num1 is "+num1);
	System.out.println("The value of num2 is "+num2);
}
 private void add()
 {
	 int res=num1+num2;
	 System.out.println("the res value is "+res);
 }
 

}