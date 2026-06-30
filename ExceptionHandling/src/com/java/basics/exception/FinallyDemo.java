package com.java.basics.exception;

import java.util.Scanner;
public class FinallyDemo {
	
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		try
		{
			int a = sc.nextInt();
			int b = sc.nextInt();
			int res = a/b;
			System.out.println(res);
		}
		catch(Exception e)
		{
			System.out.println("Exception raises");

		}
		finally
		{
			System.out.println("Statements from finally block");

		}
		System.out.println("Statements After try catch");
	}

}
