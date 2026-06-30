package com.java.oops.basics;



	public class Emp_salary {

	    int empno;
	    int empsal;

	    public int getEmpno() {
	        return empno;
	    }

	    public void setEmpno(int empno) {
	        this.empno = empno;
	    }

	    public int getEmpsal() {
	        return empsal;
	    }

	    public void setEmpsal(int empsal) {
	        this.empsal = empsal;
	    }

	    public void display() {

	        System.out.println("Employee Number : " + empno);
	        System.out.println("Salary : " + empsal);

	        if (empsal > 100000) {
	            System.out.println("Designation : Manager");
	        }
	        else if (empsal >= 75000 && empsal <= 100000) {
	            System.out.println("Designation : General Manager");
	        }
	        else if (empsal >= 50000 && empsal < 75000) {
	            System.out.println("Designation : Assistant Manager");
	        }
	        else {
	            System.out.println("Designation : Employee");
	        }
	    }
	}