package com.java.basics;
import java.util.Scanner;
public class Arraydemo {
	public static void main(String[] args) {
		int i;
		int []a =new int[10];
		Scanner sc = new Scanner(System.in);
		for(i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		for(i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}	
		System.out.println("reverse order ");

		for(i=0;i<a.length-1;i--)
		{
			System.out.println(a[i]);
		}	
		System.out.println("using for each loop ");
		
		for(int j:a)
		{
			System.out.println(j);
		}

	}
	

}
