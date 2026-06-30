package com.java.oops.basics;

public class Shape implements Rectangle, Square {

    @Override
    public void display() {
        System.out.println("Side = " + side);
        System.out.println("Length = " + len);
        System.out.println("Breadth = " + bre);
    }

    @Override
    public void area() {
        // Resolve conflict explicitly
        Rectangle.super.area();
        Square.super.area();
    }
}
    