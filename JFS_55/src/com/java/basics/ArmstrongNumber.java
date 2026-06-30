package com.java.basics;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
      
      Scanner sc=new Scanner(System.in);
      int start = sc.nextInt();
      int end = sc.nextInt();
      int armstrong,temp,sum;
      for(;start<=end;)
      {
    	  armstrong=start;
    	  sum=0;
    	  for(;start!=0;)
    	  {
    		  temp=start%10;
    		  sum=sum+temp*temp*temp;
    		  start=start/10;
    	  }
    	  start=armstrong;
    	  if(sum==armstrong)
    	  {
    		  System.out.println("Armstrong=" +armstrong);
    	  }
    	  start++;
      }
    }
}