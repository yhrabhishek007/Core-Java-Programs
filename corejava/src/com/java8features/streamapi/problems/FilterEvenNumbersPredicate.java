/*
 * Original Problem Statement:
 * 6.Write a Java program to create an ArrayList<Integer> containing 10 numbers. Use a Predicate<Integer> with a lambda expression to check whether each number is even. Print only the even numbers.
 */
package com.java8features.streamapi.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class FilterEvenNumbersPredicate {
	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(12, 7, 4, 19, 20, 33, 8, 15, 2, 11));

		Predicate<Integer> isEven = number -> number % 2 == 0;

		numbers.stream().filter(isEven).forEach(System.out::println);
	}
}
// Expected output: 12, 4, 20, 8, 2 (each on a separate line)
// Approach: filter() retains values for which the Predicate returns true.
// Complexity: O(n) time and O(1) auxiliary space, excluding stream internals.
