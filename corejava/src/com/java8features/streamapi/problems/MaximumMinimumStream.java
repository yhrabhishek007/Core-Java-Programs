/*
 * Original Problem Statement:
 * 10.Find Maximum and Minimum
 * Find the maximum and minimum number from an ArrayList<Integer> using Stream API.
 */
package com.java8features.streamapi.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MaximumMinimumStream {
	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(15, 3, 42, 8, 27));

		Optional<Integer> maximum = numbers.stream().max(Comparator.naturalOrder());
		Optional<Integer> minimum = numbers.stream().min(Comparator.naturalOrder());

		maximum.ifPresent(value -> System.out.println("Maximum: " + value));
		minimum.ifPresent(value -> System.out.println("Minimum: " + value));
	}
}
// Expected output: Maximum: 42; Minimum: 3
// Approach: max() and min() return Optional because the stream may be empty.
// Complexity: O(n) time and O(1) auxiliary space.
