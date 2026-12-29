/*
 * Original Problem Statement:
 * 24.Highest salary in each department
 * Group employees by department and find the highest-paid employee in each department.
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.stream.Collectors;

class HighestPaidEmployeeByDepartmentEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	HighestPaidEmployeeByDepartmentEmployee(int id, String name, double salary, String department) {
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

	@Override
	public String toString() {
		return name + " - " + salary;
	}
}

public class HighestPaidEmployeeByDepartment {
	public static void main(String[] args) {
		List<HighestPaidEmployeeByDepartmentEmployee> employees = Arrays.asList(
				new HighestPaidEmployeeByDepartmentEmployee(1, "Asha", 72000, "IT"),
				new HighestPaidEmployeeByDepartmentEmployee(2, "Rahul", 65000, "HR"),
				new HighestPaidEmployeeByDepartmentEmployee(3, "Meera", 88000, "IT"),
				new HighestPaidEmployeeByDepartmentEmployee(4, "Arun", 54000, "Finance"),
				new HighestPaidEmployeeByDepartmentEmployee(5, "Neha", 91000, "IT"));

		Map<String, HighestPaidEmployeeByDepartmentEmployee> highestPaid = employees.stream()
				.collect(Collectors.groupingBy(HighestPaidEmployeeByDepartmentEmployee::getDepartment,
						Collectors.collectingAndThen(
								Collectors.maxBy(
										Comparator.comparingDouble(HighestPaidEmployeeByDepartmentEmployee::getSalary)),
								optional -> optional.get())));

		highestPaid.forEach((department, employee) -> System.out.println(department + " : " + employee));
	}
}
// Expected output: IT: Neha - 91000.0; HR: Rahul - 65000.0; Finance: Arun - 54000.0.
// Approach: groupingBy() groups by department; maxBy() finds the highest salary per group.
// collectingAndThen() unwraps the non-empty Optional for each group.
// Complexity: O(n) time overall and O(d) space for department results.
