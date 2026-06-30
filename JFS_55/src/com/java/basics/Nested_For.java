package com.java.basics;
import java.util.Scanner;
public class Nested_For {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int strong=n;
		int temp,sum=0;
		for(;n!=0;)
		{
			temp=n%10;
			int product=1;
			for(int i=1;i<=temp;i++)
			{
				product=product*i;
			}
			sum=sum+product;
			n=n/10;
		}
		if(strong == sum)
		{
			System.out.println("Strong number" +strong);

		}
		sc.close();
	}

}
