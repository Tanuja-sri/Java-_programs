package com.java.basics.exception;

public class IntegerDemo {

	public static void main(String[] args) {
		
		Integer i1=100;
		Integer i2=200;
		
		String str = i1.toString(); // convert integer obj to string
		Integer i3 = Integer.getInteger(str); // integer string to obj 
		//getInteger used to get  the system property
		
		int i4 = Integer.parseInt(str); // string to integer variable
		String i5 = Integer.toBinaryString(10);
		String i6 = Integer.toOctalString(10);
		String i7 = Integer.toHexString(10);
		
		System.out.println(i1 +" "+i2 +" "+i3 +" "+i4 +" "+i5 +" "+i6 +" "+i7 +" ");
		

	}

}
