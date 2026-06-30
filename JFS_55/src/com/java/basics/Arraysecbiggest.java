package com.java.basics;
import java.util.Scanner;

public class Arraysecbiggest {

	public static void main(String[] args) {
		int []a= {13,21,50,10,35,40};
		int temp = 0;
		int big = 0;
		for(int i=0;i<a.length;i++)
		{
			
		
				if(a[i]>big) {
				temp=big;
				big=a[i];
			}
				else if(a[i]>temp&&a[i]!=big)
					temp=a[i];
			   }
		
		System.out.println(temp);

	}

}
