package com.java.oops.basics;

public interface Rectangle {
    int len = 10, bre = 20;

    void display();

    default void area() {
        int res = len * bre;
        System.out.println("Rectangle area = " + res);
    }

    static void disp() {
        System.out.println("Static disp() from Rectangle interface");
    }
}
