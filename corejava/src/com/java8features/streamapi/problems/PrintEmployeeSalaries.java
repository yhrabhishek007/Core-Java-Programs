/*
 * Original Problem Statement:
 * 21.Print only employee salaries using map().
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

class PrintEmployeeSalariesEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	PrintEmployeeSalariesEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}
}

public class PrintEmployeeSalaries {
	public static void main(String[] args) {
		List<PrintEmployeeSalariesEmployee> employees = Arrays.asList(
				new PrintEmployeeSalariesEmployee(1, "Asha", 72000, "IT"),
				new PrintEmployeeSalariesEmployee(2, "Rahul", 65000, "HR"),
				new PrintEmployeeSalariesEmployee(3, "Meera", 88000, "IT"),
				new PrintEmployeeSalariesEmployee(4, "Arun", 54000, "Finance"),
				new PrintEmployeeSalariesEmployee(5, "Neha", 91000, "IT"));

		employees.stream().map(PrintEmployeeSalariesEmployee::getSalary).forEach(System.out::println);
	}
}
// Expected output: 72000.0, 65000.0, 88000.0, 54000.0, 91000.0.
// Approach: map() projects each PrintEmployeeSalariesEmployee to its salary.
// Complexity: O(n) time and O(1) auxiliary space, excluding output.
