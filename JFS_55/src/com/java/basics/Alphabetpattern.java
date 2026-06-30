package com.java.basics;

public class Alphabetpattern {

	public static void main(String[] args) {
		int n = 65;
		for(int i=0;i<=5;i++)
		{
			for(int j=65;j<=69-i;j++)
			{
				System.out.print((char)j);
			}
			System.out.println();
		}
		

	}

}
