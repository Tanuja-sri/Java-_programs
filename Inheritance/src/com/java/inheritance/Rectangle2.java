package com.java.inheritance;

public class Rectangle2 extends Rectangle1 {

    Rectangle2(int l, int b) {
        super(l, b);
        System.out.println("Rectangle2 constructor called");
    }

    
    @Override
    void perimeter() {
        int peri = 2 * (length + breadth);
        System.out.println("Perimeter from Rectangle2 (overridden): " + peri);
    }
}
