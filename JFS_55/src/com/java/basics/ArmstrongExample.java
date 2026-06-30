package com.java.basics;

public class ArmstrongExample{
	public static void main(String[] args) 
	{
		  int num = 100;

		  while (num <= 999) {
		  int temp = num, sum = 0;

		  while (temp > 0) 
		  {
		    int digit = temp % 10;
		    sum += digit * digit * digit;
		    temp /= 10;
		  }

		  if (sum != num) 
		  {
		      num++;
		      continue;
		  }
		  System.out.println(num);
		   num++;
		  }
	 }
		

	}


