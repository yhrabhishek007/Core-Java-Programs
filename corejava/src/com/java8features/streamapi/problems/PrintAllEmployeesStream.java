/*
 * Original Problem Statement:
 * 19.Print all employees using Stream API.
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

class PrintAllEmployeesStreamEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	PrintAllEmployeesStreamEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	@Override
	public String toString() {
		return id + " " + name + " " + salary + " " + department;
	}
}

public class PrintAllEmployeesStream {
	public static void main(String[] args) {
		List<PrintAllEmployeesStreamEmployee> employees = Arrays.asList(
				new PrintAllEmployeesStreamEmployee(1, "Asha", 72000, "IT"),
				new PrintAllEmployeesStreamEmployee(2, "Rahul", 65000, "HR"),
				new PrintAllEmployeesStreamEmployee(3, "Meera", 88000, "IT"),
				new PrintAllEmployeesStreamEmployee(4, "Arun", 54000, "Finance"),
				new PrintAllEmployeesStreamEmployee(5, "Neha", 91000, "IT"));

		employees.stream().forEach(System.out::println);
	}
}
// Expected output: All five employee records.
// Approach: stream() creates a stream and forEach() performs the terminal print operation.
// Complexity: O(n) time and O(1) auxiliary space.
