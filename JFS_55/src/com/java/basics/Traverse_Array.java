package com.java.basics;

public class Traverse_Array {

	public static void main(String[] args) {
		int []arr= {1,2,4,5,7,9};
		int n = arr.length;
		int pos = 3;
		int element =88;
		// creating new array to insert new element
		int [] newArr=new int[n+1];
		// insert the values upto position
		for(int i =0; i<pos;i++)
		{
			newArr[i]=arr[i];
		}
		// insert element at specific position
		newArr[pos]=element;
		// insert remaining values inside new array
		for(int i=pos;i<n;i++)
		{
			newArr[i+1]=arr[i];
		}
		
		for(int i=0;i<newArr.length;i++)
		{
			System.out.print(newArr[i]+" ");
		}
		
		
				

	}

}
