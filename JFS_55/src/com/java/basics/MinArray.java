package com.java.basics;

public class MinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {13,21,4,5,10,35};
		
		int min = arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]<min) {
				 min = arr[i];
			}
			System.out.println("Minimum element = "+min);
		}

	}

}
