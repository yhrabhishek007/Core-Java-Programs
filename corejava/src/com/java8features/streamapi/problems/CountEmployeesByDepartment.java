/*
 * Original Problem Statement:
 * 25.Count employees in each department
 * Use groupingBy() and counting().
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class CountEmployeesByDepartmentEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	CountEmployeesByDepartmentEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}
}

public class CountEmployeesByDepartment {
	public static void main(String[] args) {
		List<CountEmployeesByDepartmentEmployee> employees = Arrays.asList(
				new CountEmployeesByDepartmentEmployee(1, "Asha", 72000, "IT"),
				new CountEmployeesByDepartmentEmployee(2, "Rahul", 65000, "HR"),
				new CountEmployeesByDepartmentEmployee(3, "Meera", 88000, "IT"),
				new CountEmployeesByDepartmentEmployee(4, "Arun", 54000, "Finance"),
				new CountEmployeesByDepartmentEmployee(5, "Neha", 91000, "IT"));

		Map<String, Long> employeeCount = employees.stream().collect(
				Collectors.groupingBy(CountEmployeesByDepartmentEmployee::getDepartment, Collectors.counting()));

		employeeCount.forEach((department, count) -> System.out.println(department + " : " + count));
	}
}
// Expected output: IT: 3; HR: 1; Finance: 1.
// Approach: groupingBy() partitions employees by department; counting() counts each group.
// Complexity: O(n) time and O(d) space for the resulting map.
