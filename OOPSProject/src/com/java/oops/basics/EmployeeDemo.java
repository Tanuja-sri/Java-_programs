package com.java.oops.basics;

public class EmployeeDemo {
	
	 private int empId;
	    private String empName;
	    static String empDept;

	    // Static block
	    static {
	        System.out.println("This is a static block statement");
	    }

	    // Non-parameterized constructor
	    EmployeeDemo() {
	        empId = 1001;
	        empName = "tanu";
	        System.out.println("Statements from non-parameterized constructor");
	    }

	    // Parameterized constructor
	    EmployeeDemo(int Id, String name) {
	        empId = Id;
	        empName = name;
	        System.out.println("Statements from parameterized constructor");
	    }

	    void display() {
	        System.out.println("The emp ID is " + empId);
	        System.out.println("The emp Name is " + empName);
	        System.out.println(empDept);
	        empDept="software";
	    }

	    static void result() {
	    	    System.out.println(empDept);
	        System.out.println("This is static method ");
	        empDept="HR";
	        
	        
	    }
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	