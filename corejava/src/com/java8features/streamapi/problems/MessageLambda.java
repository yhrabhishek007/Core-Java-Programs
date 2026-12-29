/*
 * Original Problem Statement:
 * 1.Create a functional interface Message.
 * Use a lambda expression to print "Hello Java".
 */
package com.java8features.streamapi.problems;

@FunctionalInterface
interface Message {
	void print();
}

public class MessageLambda {
	public static void main(String[] args) {
		Message message = () -> System.out.println("Hello Java");
		message.print();
	}
}
// Expected output: Hello Java
// Approach: Implement the single abstract method with a lambda expression.
// Complexity: O(1) time and O(1) auxiliary space.
