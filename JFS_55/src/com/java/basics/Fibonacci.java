package com.java.basics;

public class Fibonacci {

	public static void main(String[] args) {
		
		int n = 10; // number of terms to print
        int a = 0, b = 1;

        System.out.print("Fibonacci Series: " + a + " " + b);

        for(int i = 2; i < n; i++) {
            int c = a + b;   // next term
            System.out.print(" " + c);
            a = b;           // shift forward
            b = c;
        }

	}

}
