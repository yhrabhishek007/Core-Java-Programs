/*
 * Original Problem Statement:
 * 15.Sort employees by salary in descending order
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class SortEmployeesBySalaryDescendingEmployee {
	private final int id;
	private final String name;
	private final double salary;
	private final String department;

	SortEmployeesBySalaryDescendingEmployee(int id, String name, double salary, String department) {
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

public class SortEmployeesBySalaryDescending {
	public static void main(String[] args) {
		List<SortEmployeesBySalaryDescendingEmployee> employees = Arrays.asList(
				new SortEmployeesBySalaryDescendingEmployee(1, "Asha", 72000, "IT"),
				new SortEmployeesBySalaryDescendingEmployee(2, "Rahul", 65000, "HR"),
				new SortEmployeesBySalaryDescendingEmployee(3, "Meera", 88000, "IT"),
				new SortEmployeesBySalaryDescendingEmployee(4, "Arun", 54000, "Finance"),
				new SortEmployeesBySalaryDescendingEmployee(5, "Neha", 91000, "IT"),
				new SortEmployeesBySalaryDescendingEmployee(6, "Kiran", 60000, "HR"),
				new SortEmployeesBySalaryDescendingEmployee(7, "Priya", 75000, "Finance"),
				new SortEmployeesBySalaryDescendingEmployee(8, "Vikram", 83000, "Sales"));

		employees.stream()
				.sorted(Comparator.comparingDouble(SortEmployeesBySalaryDescendingEmployee::getSalary).reversed())
				.forEach(System.out::println);
	}
}
// Expected output: Neha, Meera, Vikram, Priya, Asha, Rahul, Kiran, Arun (descending salary).
// Approach: sorted() uses a salary comparator reversed into descending order.
// Complexity: O(n log n) time; O(n) space for sorting.
