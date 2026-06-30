package com.java.inheritance;

import java.util.Objects;

public class sampleclass {
	private int num1;
	private int num2;
	
	sampleclass() {
		
		num1=100;
		num2=200;
		
	}
	void display()
	{
		System.out.println(num1);
		System.out.println(num2);

	}
	@Override
	public String toString() {
		return "sampleclass [num1=" + num1 + ", num2=" + num2 + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(num1, num2);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		sampleclass other = (sampleclass) obj;
		return num1 == other.num1 && num2 == other.num2;
	}
	

}
