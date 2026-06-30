package com.java.basics;

public class Employees {
	int empid;
	String empname;
	public Employees(int empid, String empname) {
		super();
		this.empid=empid;
		this.empname=empname;
		}
	public Employees() {
		
	}
	@Override
	public String toString() {
		return "Employees [empid=" + empid + ", empname=" + empname + "]";
	}

}



