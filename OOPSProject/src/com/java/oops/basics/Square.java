package com.java.oops.basics;

public interface Square {
    int side = 100;

    void display();

    default void area() {
        int res = side * side;
        System.out.println("Square area = " + res);
    }
}
