package com.java.basics;

import java.io.IOException;
import java.util.Scanner;
public class switchExample1 {
	public static void main(String[] args)throws IOException {
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		char option;
		do {
			System.out.println("Enter the operator to perform ");
			char ch = (char)(System.in.read());
			switch(ch)
			{
			case '+':
				{
					int res = num1+num2;
					System.out.println("The addition is "+res);
					break;
				}
			case '-':
			{
				int res = num1-num2;
				System.out.println("The subtraction is "+res);
				break;
			}
			case '*':
			{
				int res = num1*num2;
				System.out.println("The multiplication is "+res);
				break;
				
			}
			case '/':
			{
				int res = num1/num2;
				System.out.println("The division is "+res);
				break;
			}
				}
			System.out.println("do you want perform another operation ");
			option=sc.next().charAt(0);
		}
		while(option=='Y' || option=='y');
	}
	
}


		