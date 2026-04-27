package com.college.service;

public class StudentService {
	public double calculateDiscountedFee(String department, double fee) {
        if (department.equalsIgnoreCase("IT")) {
            return fee - (fee * 0.10);
        }
        return fee;
    }
}
