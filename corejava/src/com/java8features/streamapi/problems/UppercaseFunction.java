/*
 * Original Problem Statement:
 * 7.Write a Java program to create a Function<String, String> using a lambda expression. Accept a string as input and convert the given string into uppercase using the Function.
 */
package com.java8features.streamapi.problems;

import java.util.Scanner;
import java.util.function.Function;

public class UppercaseFunction {
	public static void main(String[] args) {
		Function<String, String> toUppercase = text -> text.toUpperCase();

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("Enter a string: ");
			String input = scanner.nextLine();
			System.out.println("Uppercase: " + toUppercase.apply(input));
		}
	}
}
// Example input: Java Stream API
// Expected output: Uppercase: JAVA STREAM API
// Approach: Function<T, R> transforms an input into a result; apply() invokes it.
// Complexity: O(n) time and O(n) space for the resulting string.
