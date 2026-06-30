package com.java.basics;


public class MultiplecatchDemo {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3};
		try {
			System.out.println(arr[5]);    // out of bounds!
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic problem: " + e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index problem: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("General problem: " + e.getMessage());
		}
		System.out.println("Program continues...");
	}
 }


	


