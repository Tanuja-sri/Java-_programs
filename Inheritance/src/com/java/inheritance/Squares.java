package com.java.inheritance;

public class Squares extends Shape {
	 int side;

	    Squares(int s) {
	        side = s;
	    }

	    void area() {
	        int res = side * side;
	        System.out.println("Area of Squares: " + res);
	    }
	}


