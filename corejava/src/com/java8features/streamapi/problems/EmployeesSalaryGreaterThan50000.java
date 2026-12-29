/*
 * Original Problem Statement:
 * 22.Print employees whose salary is greater than 50000.
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

class EmployeesSalaryGreaterThan50000Employee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	EmployeesSalaryGreaterThan50000Employee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return name + " - " + salary;
	}
}

public class EmployeesSalaryGreaterThan50000 {
	public static void main(String[] args) {
		List<EmployeesSalaryGreaterThan50000Employee> employees = Arrays.asList(
				new EmployeesSalaryGreaterThan50000Employee(1, "Asha", 72000, "IT"),
				new EmployeesSalaryGreaterThan50000Employee(2, "Rahul", 65000, "HR"),
				new EmployeesSalaryGreaterThan50000Employee(3, "Meera", 88000, "IT"),
				new EmployeesSalaryGreaterThan50000Employee(4, "Arun", 54000, "Finance"),
				new EmployeesSalaryGreaterThan50000Employee(5, "Neha", 91000, "IT"));

		employees.stream().filter(employee -> employee.getSalary() > 50000).forEach(System.out::println);
	}
}
// Expected output: All five employees in this sample.
// Approach: filter() keeps employees with salary strictly greater than 50000.
// Complexity: O(n) time and O(1) auxiliary space.
