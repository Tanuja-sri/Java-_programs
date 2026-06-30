package com.java.basics;

public class DeleteElement {

	public static void main(String[] args) {
		
		int [] arr = {21,13,11,4,5,10,35};
		int n=arr.length;
		int pos = 2;
		
		
		for(int i=pos;i<n-1;i++)
		{
			arr[i]=arr[i+1];
			
		}
		n--;
		for(int i=0;i<n;i++)
		{
			System.out.print(arr[i] + " ");
		}



	}

}
