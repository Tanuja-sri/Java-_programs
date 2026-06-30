package com.java.basics.exception;

public class ThrowDemo {

	public static void displayException()
	{
		try
		{
			throw new NullPointerException("operation perform with variable having null");
		}
		catch(Exception e)
		{
			System.out.println(e);
			throw e;
		}

	}

}
