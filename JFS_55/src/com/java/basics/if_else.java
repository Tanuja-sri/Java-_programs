package com.java.basics;

import java.util.Scanner;

public class if_else {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int balance = 30000;
		System.out.println("enter the amount ");
		int amount = sc.nextInt();
		
		
     
		if(amount<=balance)
		{
			System.out.println("payment Successful");
		}
		
		else {
			System.out.println("Insufficient");
		}
	}

}
