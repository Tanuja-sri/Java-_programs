package com.java.Strings.basics;

public class StringDemo {
	
	String str1 = "codegnan";
	String str2 = new String("codegnan");

	public  void stringComparision(String str1,String str2) {
		
		if(str1==str2)   // if(str1==str2) checks references
		{
			System.out.println("both are equal");
		}else {
			System.out.println("Both are not equal");
		}		

	}

}
