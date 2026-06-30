package com.java.basics;

import java.util.Collections;

public class EmployeeDemo {

	public static void main(String[] args) {
		
		
		ArrayList<Employees> a1 = new ArrayList();
		
		a1.add(new Employees(123, "Tanu"));
		a1.add(new Employees(218, "sony"));
		a1.add(new Employees(135, "Teju"));
		a1.add(new Employees(235, "Tanuja"));
		
		System.out.println(a1);
		
		Comparator<Employees> c=(e1,e2)->(e1.empid <   e2.empid)?-1:(e1.empid  > e2.empid)?1:0;
		
		Collections.sort(a1,c);
		System.out.println(a1);

	}

}
