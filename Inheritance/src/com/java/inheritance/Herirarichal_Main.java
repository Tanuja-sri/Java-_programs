
package com.java.inheritance;

public class Herirarichal_Main {
    public static void main(String[] args) {
        Rectangle1 r1 = new Rectangle1(10, 20);
        r1.display();
        r1.area();
        r1.perimeter();

        Rectangle2 r2 = new Rectangle2(15, 25);
        r2.display();
        r2.area();       // inherits area from Rectangle1
        r2.perimeter();  // overridden in Rectangle2
    }
}
