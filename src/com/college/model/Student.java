package com.college.model;

public class Student extends Person{
	private String studentId;
    private String department;
    private String courseName;
	public Student() {
		super();
	}
	public Student(String name, int age, int contactNumber) {
	}
	public Student(String studentId, String department, String courseName) {
		super();
		this.studentId = studentId;
		this.department = department;
		this.courseName = courseName;
	}
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	 public void displayStudentDetails() {
	        System.out.println("Name: " + getName());
	        System.out.println("Age: " + getAge());
	        System.out.println("Contact: " + getContactNumber());
	        System.out.println("Student ID: " + studentId);
	        System.out.println("Department: " + department);
	        System.out.println("Course: " + courseName);
	 }
}
