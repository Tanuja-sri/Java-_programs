package com.java.oops.basics;

class Staticclass_Main {
	 public static void main(String[] args) {
		   EmployeeDemo e1 = new EmployeeDemo();   // calls default constructor
		   e1.display();

		   EmployeeDemo e2 = new EmployeeDemo(2002, "sony"); // calls parameterized constructor
		   e2.display();

		        // Calling static method
		    EmployeeDemo.result();
		    }
		

	}


