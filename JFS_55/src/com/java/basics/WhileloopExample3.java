package com.java.basics;

public class WhileloopExample3 {

	public static void main(String[] args) {
		int n = 9;
		for(int i=1;i<=n;i++) {
			int k;
			for(k=1;k<i;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=(n-(i*2));j++) {
			  System.out.print(j+" ");

			}
			System.out.println();

		}

	}

}
