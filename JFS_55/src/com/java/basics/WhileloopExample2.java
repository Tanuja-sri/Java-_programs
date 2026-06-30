package com.java.basics;

public class WhileloopExample2 {

	public static void main(String[] args) {
		int n = 5;
		for(int i=5;i>=1;i--) {
			int k;
			for(k=5;k>i;k--) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
			  System.out.print(j);

			}
			System.out.println();

		}

	}

}
