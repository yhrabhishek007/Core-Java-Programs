/*
 * Original Problem Statement:
 * 14.Find the second-highest salary.
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class SecondHighestSalaryEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	SecondHighestSalaryEmployee(int id, String name, double salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return name + " - " + salary;
	}
}

public class SecondHighestSalary {
	public static void main(String[] args) {
		List<SecondHighestSalaryEmployee> employees = Arrays.asList(
				new SecondHighestSalaryEmployee(1, "Asha", 72000, "IT"),
				new SecondHighestSalaryEmployee(2, "Rahul", 65000, "HR"),
				new SecondHighestSalaryEmployee(3, "Meera", 88000, "IT"),
				new SecondHighestSalaryEmployee(4, "Arun", 54000, "Finance"),
				new SecondHighestSalaryEmployee(5, "Neha", 91000, "IT"),
				new SecondHighestSalaryEmployee(6, "Kiran", 60000, "HR"),
				new SecondHighestSalaryEmployee(7, "Priya", 75000, "Finance"),
				new SecondHighestSalaryEmployee(8, "Vikram", 83000, "Sales"));

		Optional<Double> secondHighest = employees.stream().map(SecondHighestSalaryEmployee::getSalary).distinct()
				.sorted(Comparator.reverseOrder()).skip(1).findFirst();

		secondHighest.ifPresent(value -> System.out.println("Second-highest salary: " + value));
	}
}
// Expected output: Second-highest salary: 88000.0
// Approach: Extract salaries, remove duplicates, sort descending, skip the highest.
// Stream API: map(), distinct(), sorted(), skip(), findFirst().
// Complexity: O(n log n) time and O(n) space.
