package com.java.basics;

public class JaggedArray1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{13,5},{21,8,4,5},{10,35,4}};
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
		}

	}

}