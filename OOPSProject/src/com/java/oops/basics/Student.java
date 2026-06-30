package com.java.oops.basics;

public class Student {
	private int studentId;
	private String studentName;
	static String dept;
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public static String getDept() {
		return dept;
	}
	public static void setDept(String dept) {
		Student.dept = dept;
	}
	
	public void display()
	{
		System.out.println("-------------------------");
		System.out.println("studentId "+studentId);
		System.out.println("studentName "+studentName);
		System.out.println("dept "+dept);
		System.out.println("-------------------------");
		

	}

}
