package com.java.basics.exception;

public class ByteDemo {

	public static void main(String[] args) {
		
		byte b1 = 10;
		byte b2 = 20;
		
		Byte obj2 = new Byte(b1);
		Byte obj1 = 10; // auto boxing
		
		if(b1==obj1)
		// if(obj2==obj1) both are objects compares reference return not equal
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not Equal");
		}
		
		System.out.println(Byte.MAX_VALUE);

		System.out.println(Byte.MIN_VALUE);
		
		System.out.println(Byte.SIZE); // SIZE returns in bits
		
		
		// parseByte => convert from string to byte
		
		String str = obj1.toString();
		byte b4 = Byte.parseByte(str); // only the form gets converted not value
		

	}

}
