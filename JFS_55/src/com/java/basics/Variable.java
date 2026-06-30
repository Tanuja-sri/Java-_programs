package com.java.basics;

import java.util.Scanner;

public class Variable {
  
	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        sc.nextLine();
        float mark = sc.nextFloat();
        sc.nextLine();
        double marks = sc.nextDouble();
        sc.nextLine();
        String name = sc.nextLine();
        
        System.out.println("enter value of age "+age);
        System.out.println("enter mark "+mark);
        System.out.println("enter the marks "+marks);
        System.out.println("my name is "+name);     
	}
	
	
}
