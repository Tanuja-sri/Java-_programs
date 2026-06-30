package com.java.basics;
import java.util.Scanner;

public class ForLoopExample1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		int count;
		for(;start<=end;)
		{
			count = 0;
			for(int i=1;i<=start;i++)
			{
				if(start%i==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.println("Prime No "+start);
			}
			start++;
		}
           sc.close();
	}

}
