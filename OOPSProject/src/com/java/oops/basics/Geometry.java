package com.java.oops.basics;

public class Geometry implements Circle, Triangle {

	@Override
	public void displayT() {
		System.out.println("The value of base "+base);
		System.out.println("The value of height "+height);


	}

	@Override
	public int areaT() {
		int res = (base * height)/2;
		System.out.println("The area of Triangle "+res);
		return res;
	}

	@Override
	public void displayC() {
		System.out.println("The area of circle ");


	}

	@Override
	public double areaC(int radius) {
		double res = pi*radius*radius;
		System.out.println("The area of Circle "+res);

		return res;
	}

}
