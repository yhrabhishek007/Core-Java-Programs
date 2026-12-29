/*
 * Original Problem Statement:
 * 20.Print only employee names using map().
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

class PrintEmployeeNamesEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	PrintEmployeeNamesEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public String getName() {
		return name;
	}
}

public class PrintEmployeeNames {
	public static void main(String[] args) {
		List<PrintEmployeeNamesEmployee> employees = Arrays.asList(
				new PrintEmployeeNamesEmployee(1, "Asha", 72000, "IT"),
				new PrintEmployeeNamesEmployee(2, "Rahul", 65000, "HR"),
				new PrintEmployeeNamesEmployee(3, "Meera", 88000, "IT"),
				new PrintEmployeeNamesEmployee(4, "Arun", 54000, "Finance"),
				new PrintEmployeeNamesEmployee(5, "Neha", 91000, "IT"));

		employees.stream().map(PrintEmployeeNamesEmployee::getName).forEach(System.out::println);
	}
}
// Expected output: Asha, Rahul, Meera, Arun, Neha.
// Approach: map() transforms each PrintEmployeeNamesEmployee into its name.
// Complexity: O(n) time and O(1) auxiliary space, excluding output.
