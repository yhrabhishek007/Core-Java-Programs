/*
 * Original Problem Statement:
 * 3.Write a lambda expression to check given perfect number or not
 */
package com.java8features.streamapi.problems;

import java.util.function.IntPredicate;

public class PerfectNumberLambda {
	public static void main(String[] args) {
		IntPredicate isPerfect = number -> {
			if (number <= 1)
				return false;
			int sum = 1;
			for (int i = 2; i <= number / i; i++) {
				if (number % i == 0) {
					sum += i;
					if (i != number / i)
						sum += number / i;
				}
			}
			return sum == number;
		};

		int number = 28;
		System.out.println(number + " is perfect: " + isPerfect.test(number));
	}
}
// Expected output: 28 is perfect: true
// Approach: Add proper divisors in pairs up to the square root.
// Stream API note: IntPredicate is a Java functional interface; the check is implemented by a lambda.
// Complexity: O(sqrt(n)) time and O(1) auxiliary space.
