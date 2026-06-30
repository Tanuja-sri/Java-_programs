package com.java.oops.basics;

public class FirstExample {
	 public int getNum1() {
		return num1;          // return is datatype
	}
	public void setNum1(int num1) { // return is always void 
		this.num1 = num1;
	}
	public int getNum2() {
		return num2;
	}
	public void setNum2(int num2) {
		this.num2 = num2;
	}
	 int num1;
	 int num2; //package access modifier (or) default
	 
	 public void display() {
		 System.out.println(num1);
		 System.out.println(num2);
	 }

}
