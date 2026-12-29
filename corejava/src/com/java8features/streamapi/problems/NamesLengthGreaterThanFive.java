/*
 * Original Problem Statement:
 * 11.Create a list of names and print names whose length is greater than 5.
 */
package com.java8features.streamapi.problems;

import java.util.Arrays;
import java.util.List;

public class NamesLengthGreaterThanFive {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Abhishek", "Ravi", "Sanjana", "Amit", "Priyanka");

		names.stream().filter(name -> name.length() > 5).forEach(System.out::println);
	}
}
// Expected output: Abhishek, Sanjana, Priyanka
// Approach: filter() checks each name's length.
// Complexity: O(n * k) time where k is average name length; O(1) auxiliary space.
