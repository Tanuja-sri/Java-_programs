package com.java.basics.exception;

import java.util.Scanner;

public class NestedTryCatch {
	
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
			catch(Exception e)
			{
				System.out.println("From Inner catch"+e);
			}
			}
			catch(Exception e)
			{
				System.out.println("From outer catch"+e);
			}
				
		}
	}


