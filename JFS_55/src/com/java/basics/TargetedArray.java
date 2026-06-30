package com.java.basics;
import java.util.Scanner;
public class TargetedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr[] = {13,21,4,5,10,35};
		System.out.println("Enter the element to be found ");
		int target = sc.nextInt();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target)
			{
				System.out.println("Element found " + arr[i]);
				return;
			}
				
			
		}

	}

	}
