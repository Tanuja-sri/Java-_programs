
	package com.java.inheritance;

	public class Rectangles extends Shape {
	    int len;
	    int bre;

	    Rectangles(int l, int b) {
	        len = l;
	        bre = b;
	    }

	    void area() {
	        int res = len * bre;
	        System.out.println("Area of Rectangles: " + res);
	    }
	}
