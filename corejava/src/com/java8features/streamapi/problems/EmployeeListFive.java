/*
 * Original Problem Statement:
 * 16.Create an ArrayList<EmployeeListFiveEmployee> containing 5 employees.
 */
package com.java8features.streamapi.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class EmployeeListFiveEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	EmployeeListFiveEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public String getDepartment() {
		return department;
	}

	@Override
	public String toString() {
		return id + " " + name + " " + salary + " " + department;
	}
}

public class EmployeeListFive {
	public static void main(String[] args) {
		List<EmployeeListFiveEmployee> employees = new ArrayList<>(
				Arrays.asList(new EmployeeListFiveEmployee(1, "Asha", 72000, "IT"),
						new EmployeeListFiveEmployee(2, "Rahul", 65000, "HR"),
						new EmployeeListFiveEmployee(3, "Meera", 88000, "IT"),
						new EmployeeListFiveEmployee(4, "Arun", 54000, "Finance"),
						new EmployeeListFiveEmployee(5, "Neha", 91000, "IT")));

		employees.forEach(System.out::println);
	}
}
// Expected output: Details of the five employees.
// Approach: ArrayList stores EmployeeListFiveEmployee objects and forEach() prints each record.
// Complexity: O(n) time and O(n) space for the list.
