package com.java.basics;

import java.util.Scanner;

public class WhileloopExample {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		   while(n1<=n2)
		   {
			   if(n1%2!=0) 
			   {
				   n1++;
				   continue;
			   }
			   System.out.println(n1);
			   n1++;
		   }

	}

}
