package com.java.basics.exception;


import java.util.Scanner;
public class TryCatchFinally {
	public void displayException()
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		try
		{
			int res = a/b;
			System.out.println("The res value "+res);
		try
		{
			int [] arr= {1,2,3,4,5};
			arr[10]=100;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Inner catch "+e);
		}
		finally {
			System.out.println("Inner finally always executes");
		}
		}
		catch (ArithmeticException e) {
            System.out.println("Outer catch " + e);
        } finally {
            System.out.println("Outer finally always executes");
        }

		}
}
