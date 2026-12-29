/*
 * Original Problem Statement:
 * 8.Write a Java program to create a Supplier<Integer> using a lambda expression. The Supplier should generate and return a random number between 1 and 100. Call the Supplier and print the generated number.
 */
package com.java8features.streamapi.problems;

import java.util.function.Supplier;
import java.util.concurrent.ThreadLocalRandom;

public class RandomNumberSupplier {
	public static void main(String[] args) {
		Supplier<Integer> randomNumber = () -> ThreadLocalRandom.current().nextInt(1, 101);

		System.out.println("Generated number: " + randomNumber.get());
	}
}
// Expected output: A random integer from 1 through 100.
// Approach: Supplier<T> takes no input and returns a value; get() calls it.
// Complexity: O(1) time and O(1) auxiliary space.
