package com.java.inheritance;

public class Rectangle extends Shape {
	int len, bre;

    Rectangle(int l, int b) {
        len = l;
        bre = b;
    }

    void area() {
        int res = len * bre;
        System.out.println("Area of Rectangle: " + res);
    }
}
	


