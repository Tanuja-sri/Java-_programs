package com.java.basics.exception;

import java.util.Scanner;

public class ExceptionDemo {
	
	
	public void sampleException()
	{
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		try
		{
			
		
		int res = a/b;
		System.out.println("The value of result "+res);
		}
		catch(Exception e)
		{
			System.out.println(e);
			e.printStackTrace();
		}
		System.out.println("After raising Exception");
		
	}

	

}
