
	package com.java.inheritance;

	public class Rectangle1 extends Shapes {

	    Rectangle1(int l, int b) {
	        length = l;
	        breadth = b;
	        System.out.println("Rectangle1 constructor called");
	    }

	    @Override
	    void area() {
	        int res = length * breadth;
	        System.out.println("Area from Rectangle1: " + res);
	    }

	    @Override
	    void perimeter() {
	        int peri = 2 * (length + breadth);
	        System.out.println("Perimeter from Rectangle1: " + peri);
	    }
	}



