/*
 * Original Problem Statement:
 * 9.Create an EmployeeConsumerEmployee class with id, name, and salary. Create an ArrayList<EmployeeConsumerEmployee> containing 5 employees. Use a Consumer<EmployeeConsumerEmployee> to print the details of every employee.
 */
package com.java8features.streamapi.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

class EmployeeConsumerEmployee {
	private final int id;
	private final String name;
	private final double salary;

	EmployeeConsumerEmployee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "EmployeeConsumerEmployee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
	}
}

public class EmployeeConsumer {
	public static void main(String[] args) {
		List<EmployeeConsumerEmployee> employees = new ArrayList<>(Arrays.asList(
				new EmployeeConsumerEmployee(1, "Asha", 52000), new EmployeeConsumerEmployee(2, "Rahul", 48000),
				new EmployeeConsumerEmployee(3, "Meera", 61000), new EmployeeConsumerEmployee(4, "Arun", 55000),
				new EmployeeConsumerEmployee(5, "Neha", 50000)));

		Consumer<EmployeeConsumerEmployee> printEmployee = employee -> System.out.println(employee);
		employees.forEach(printEmployee);
	}
}
// Expected output: Details of all five employees, one per line.
// Approach: Consumer<EmployeeConsumerEmployee> accepts an employee and performs a print action.
// Complexity: O(n) time and O(1) auxiliary space.
