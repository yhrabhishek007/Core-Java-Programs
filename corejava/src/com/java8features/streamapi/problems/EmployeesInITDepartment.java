/*
 * Original Problem Statement:
 * 23.Print employees who belong to the "IT" department.
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

class EmployeesInITDepartmentEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	EmployeesInITDepartmentEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}

	@Override
	public String toString() {
		return name + " - " + department;
	}
}

public class EmployeesInITDepartment {
	public static void main(String[] args) {
		List<EmployeesInITDepartmentEmployee> employees = Arrays.asList(
				new EmployeesInITDepartmentEmployee(1, "Asha", 72000, "IT"),
				new EmployeesInITDepartmentEmployee(2, "Rahul", 65000, "HR"),
				new EmployeesInITDepartmentEmployee(3, "Meera", 88000, "IT"),
				new EmployeesInITDepartmentEmployee(4, "Arun", 54000, "Finance"),
				new EmployeesInITDepartmentEmployee(5, "Neha", 91000, "IT"));

		employees.stream().filter(employee -> "IT".equals(employee.getDepartment())).forEach(System.out::println);
	}
}
// Expected output: Asha - IT, Meera - IT, Neha - IT.
// Approach: filter() selects employees whose department equals "IT".
// Complexity: O(n) time and O(1) auxiliary space.
