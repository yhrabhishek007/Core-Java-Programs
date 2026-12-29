/*
 * Original Problem Statement:
 * 18.Department-Wise Average Salary
 * Find the average salary for each department.
 * Java
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class DepartmentWiseAverageSalaryEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	DepartmentWiseAverageSalaryEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}
}

public class DepartmentWiseAverageSalary {
	public static void main(String[] args) {
		List<DepartmentWiseAverageSalaryEmployee> employees = Arrays.asList(
				new DepartmentWiseAverageSalaryEmployee(1, "Asha", 72000, "IT"),
				new DepartmentWiseAverageSalaryEmployee(2, "Rahul", 65000, "HR"),
				new DepartmentWiseAverageSalaryEmployee(3, "Meera", 88000, "IT"),
				new DepartmentWiseAverageSalaryEmployee(4, "Arun", 54000, "Finance"),
				new DepartmentWiseAverageSalaryEmployee(5, "Neha", 91000, "IT"));

		Map<String, Double> averageSalary = employees.stream()
				.collect(Collectors.groupingBy(DepartmentWiseAverageSalaryEmployee::getDepartment,
						Collectors.averagingDouble(DepartmentWiseAverageSalaryEmployee::getSalary)));

		averageSalary.forEach((department, average) -> System.out.println(department + " average salary: " + average));
	}
}
// Expected output: IT: 83666.666..., HR: 65000.0, Finance: 54000.0.
// Approach: groupingBy() creates department groups; averagingDouble() calculates each group's mean.
// Complexity: O(n) time and O(d) result space, where d is the number of departments.
