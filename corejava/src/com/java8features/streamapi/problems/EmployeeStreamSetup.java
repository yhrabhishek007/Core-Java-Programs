/*
 * Original Problem Statement:
 * 13.Create an EmployeeStreamSetupEmployee class with id, name, salary, and department. Create 8 employees and use Stream API to
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

class EmployeeStreamSetupEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	EmployeeStreamSetupEmployee(int id, String name, double salary, String department) {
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
		return "EmployeeStreamSetupEmployee{id=" + id + ", name='" + name + "', salary=" + salary + ", department='"
				+ department + "'}";
	}
}

public class EmployeeStreamSetup {
	public static void main(String[] args) {
		List<EmployeeStreamSetupEmployee> employees = createEmployees();

		// The supplied question ends after "use Stream API to".
		// This starter demonstrates streaming all 8 records; see the following
		// employee problem files for the requested salary and department operations.
		employees.stream().forEach(System.out::println);
	}

	public static List<EmployeeStreamSetupEmployee> createEmployees() {
		return Arrays.asList(new EmployeeStreamSetupEmployee(1, "Asha", 72000, "IT"),
				new EmployeeStreamSetupEmployee(2, "Rahul", 65000, "HR"),
				new EmployeeStreamSetupEmployee(3, "Meera", 88000, "IT"),
				new EmployeeStreamSetupEmployee(4, "Arun", 54000, "Finance"),
				new EmployeeStreamSetupEmployee(5, "Neha", 91000, "IT"),
				new EmployeeStreamSetupEmployee(6, "Kiran", 60000, "HR"),
				new EmployeeStreamSetupEmployee(7, "Priya", 75000, "Finance"),
				new EmployeeStreamSetupEmployee(8, "Vikram", 83000, "Sales"));
	}
}
// Expected output: Details of the 8 employees.
// Approach: Store the employee records in a List and process them with stream().
// Complexity: O(n) time and O(1) auxiliary space for printing.
