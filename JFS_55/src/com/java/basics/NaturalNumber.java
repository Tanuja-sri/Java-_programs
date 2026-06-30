package com.java.basics;

import java.util.Scanner;

public class NaturalNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		  System.out.println("Enter the n1 value ");
	      int n1 = sc.nextInt();
		  System.out.println("Enter the n2 value ");
	      int n2 = sc.nextInt();
	      
          if(n1>n2){
              System.out.print("n1 is greater "+n1);

          }else{
	      System.out.print("n2 is greater "+n2);
     sc.close();
	     }
    }
}
