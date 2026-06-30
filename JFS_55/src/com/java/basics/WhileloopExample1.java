package com.java.basics;

public class WhileloopExample1 {

	    public static void main(String[] args) {
	        int rows = 5; 
	        int i = 0;   

	        
	        while (i < rows) {
	            
	            
	            int space = 0;
	            while (space < i) {
	                System.out.print("  "); 
	                space++;
	            }

	            
	            int num = 1;
	            while (num <= rows - i) {
	                System.out.print(num + " ");
	                num++;
	            }

	            
	            System.out.println();
	            i++;
	        }
	    }
	}
