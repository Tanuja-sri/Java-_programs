package com.java.basics;

import java.util.Arrays;

public class updateElement {

public static void Update_element(int arr[],int size,int pos,int newVal)
{
	if(pos<0 || pos>size)
	{
		
		System.out.println("invalid position");
	}
	else
	{
		arr[pos]=newVal;
		System.out.println("updated data :"+pos +newVal);

		
	}
}
public static void main(String[] args)
{
	int arr[] = {2,4,6,8,10};
	UpdateElement.updateElement(arr,arr.length,3,77);
	System.out.println(Arrays.toString(arr));

}


}
