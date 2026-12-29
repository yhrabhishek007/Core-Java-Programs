/*
 * Original Problem Statement:
 * 4.Write a lambda expression to check given prime number or not
 */
package com.java8features.streamapi.problems;

import java.util.function.IntPredicate;

public class PrimeNumberLambda {
	public static void main(String[] args) {
		IntPredicate isPrime = number -> {
			if (number < 2)
				return false;
			for (int i = 2; i <= number / i; i++) {
				if (number % i == 0)
					return false;
			}
			return true;
		};

		int number = 29;
		System.out.println(number + " is prime: " + isPrime.test(number));
	}
}
// Expected output: 29 is prime: true
// Approach: Test divisors only up to the square root of the number.
// Complexity: O(sqrt(n)) time and O(1) auxiliary space.
