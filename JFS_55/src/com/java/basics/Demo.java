package com.java.basics;

public class Demo {

	public static void main(String[] args) {
		String name[] = {"Tanu","kedhar","eswar","teju"};
		
		System.out.println(name[0]);
		System.out.println(name[1]);
		System.out.println(name[2]);
		System.out.println(name[3]);
		
		for(int i=name.length-1;i>=0;i--)  //for(i=3;i>=0;i++)  reverse array
		{
			System.out.print(name[i]+" ");
		}
		
		System.out.println("----------------");

		for(int i=0;i<4;i++)
		{
			System.out.print(name[i]+" ");
		}
	}

}
