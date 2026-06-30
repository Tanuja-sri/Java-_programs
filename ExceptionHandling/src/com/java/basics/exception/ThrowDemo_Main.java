package com.java.basics.exception;

public class ThrowDemo_Main {

	public static void main(String[] args) {
		
		ThrowDemo t1 = new ThrowDemo();
		try
		{
		ThrowDemo.displayException();
		}
		catch(Exception e)
		{
			System.out.println("Rethrowed object "+ e);
		}

	}

}
