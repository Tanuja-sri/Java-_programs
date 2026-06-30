package com.java.inheritance;

public class Circles extends Shape {
	
	double radius;

    Circles(double r) {
        radius = r;
    }

    void area() {
        double res = Math.PI * radius * radius;
        System.out.println("Area of Circles: " + res);
    }
}


