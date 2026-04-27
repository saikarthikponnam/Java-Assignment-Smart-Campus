package com.college.app;

import java.util.Scanner;
import com.college.model.Student;
import com.college.model.Course;
import com.college.service.StudentService;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Student Id: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();

        Student student = new Student(studentId, dept, courseName);
        student.setName(name);
        student.setAge(age);
        student.setContactNumber(contact);

        Course course = new Course("C101", courseName, fee);

        StudentService service = new StudentService();
        double finalFee = service.calculateDiscountedFee(dept, fee);

        // Output
        System.out.println("\n--- Student Details ---");
        student.displayStudentDetails();
        System.out.println("Original Fee: " + fee);

        if (dept.equalsIgnoreCase("IT")) {
            System.out.println("Discount Applied: 10%");
        } else {
            System.out.println("Discount Applied: 0%");
        }

        System.out.println("Final Payable Fee: " + finalFee);

        sc.close();
    }
}