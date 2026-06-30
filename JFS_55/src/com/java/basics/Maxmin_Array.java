package com.java.basics;

public class Maxmin_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {21,13,4,5,10,35};
		int max = arr[0];
		int min = arr[0];
		for(int i=1;i<arr.length;i++)
		{
			if(max < arr[i])
			{
				max=arr[i];
			}
			if(min > arr[i])
			{
				min = arr[i];
			}
			
		}
		System.out.println("maximum element "+max);
		System.out.println("minimum element "+min);

	}

}
