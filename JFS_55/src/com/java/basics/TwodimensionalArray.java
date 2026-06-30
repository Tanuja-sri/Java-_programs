package com.java.basics;
import java.util.Scanner;
public class TwodimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j;
		int [][]arr=new int[3][3];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array values");
		
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("The given values are ");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.println(arr[i][j]);

			}
		}

	}

}
