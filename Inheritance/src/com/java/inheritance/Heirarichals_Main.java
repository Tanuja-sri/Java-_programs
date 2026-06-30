package com.java.inheritance;

public class Heirarichals_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Circles c = new Circles(7.5);
        c.display();   
        c.area();

        Rectangle r = new Rectangle(10, 20);
        r.display();
        r.area();

        Squares s = new Squares(15);
        s.display();
        s.area();
    }


	}


