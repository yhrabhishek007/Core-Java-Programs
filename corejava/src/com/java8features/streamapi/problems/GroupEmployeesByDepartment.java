/*
 * Original Problem Statement:
 * 17.Department-Wise Employees Group employees based on department .
 */
package com.java8features.streamapi.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class GroupEmployeesByDepartmentEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	GroupEmployeesByDepartmentEmployee(int id, String name, double salary, String department) {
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
		return name + " (" + salary + ")";
	}
}

public class GroupEmployeesByDepartment {
	public static void main(String[] args) {
		List<GroupEmployeesByDepartmentEmployee> employees = new ArrayList<>(
				Arrays.asList(new GroupEmployeesByDepartmentEmployee(1, "Asha", 72000, "IT"),
						new GroupEmployeesByDepartmentEmployee(2, "Rahul", 65000, "HR"),
						new GroupEmployeesByDepartmentEmployee(3, "Meera", 88000, "IT"),
						new GroupEmployeesByDepartmentEmployee(4, "Arun", 54000, "Finance"),
						new GroupEmployeesByDepartmentEmployee(5, "Neha", 91000, "IT")));

		Map<String, List<GroupEmployeesByDepartmentEmployee>> grouped = employees.stream()
				.collect(Collectors.groupingBy(GroupEmployeesByDepartmentEmployee::getDepartment));

		grouped.forEach((department, team) -> System.out.println(department + " : " + team));
	}
}
// Expected output: IT has Asha, Meera, Neha; HR has Rahul; Finance has Arun.
// Approach: groupingBy() groups employees using their department as the map key.
// Complexity: O(n) average time and O(n) space.
