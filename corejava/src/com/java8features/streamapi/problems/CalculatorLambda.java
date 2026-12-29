/*
 * Original Problem Statement:
 * 2.Create a functional interface Calculator.
 * Take two integers and return their sum using lambda.
 */
package com.java8features.streamapi.problems;

@FunctionalInterface
interface Calculator {
	int add(int a, int b);
}

public class CalculatorLambda {
	public static void main(String[] args) {
		Calculator calculator = (a, b) -> a + b;
		System.out.println("Sum: " + calculator.add(10, 20));
	}
}
// Expected output: Sum: 30
// Approach: The lambda supplies the implementation of Calculator.add().
// Complexity: O(1) time and O(1) auxiliary space.
