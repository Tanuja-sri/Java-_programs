
	package com.java.basics;
	import java.util.Scanner;
	public class StrongNumber {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int start=sc.nextInt();
			int end=sc.nextInt();
			
			for(;start<=end;)
			{
				int strong=start;
				int temp,sum=0;
				for(;start!=0;)
				{
				   temp=start%10;
				   int product=1;
				   for(int i=1;i<=temp;i++)
				    {
					    product=product*i;
				    }
				 sum=sum+product;
				  start=start/10;
				  
			}
				start=strong;
			
		}

	}
}