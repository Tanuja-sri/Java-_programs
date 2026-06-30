package com.java.oops.basics;

public class Student_Main {

	public static void main(String[] args) {
		Student.setDept("Electrical");
		
		
		Student s1 = new Student();
		s1.setStudentId(235);
		s1.setStudentName("Tanu");
		s1.display();
		
		Student s2 = new Student();
		s2.setStudentId(210);
		s2.setStudentName("kedhar");
		s2.display();
		

	}

}
