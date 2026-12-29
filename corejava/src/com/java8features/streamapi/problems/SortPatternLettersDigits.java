/*
 * Original Problem Statement:
 * 5.Write a java program for correct the pattrean: 
 *      input : ACEBD534FG12
 *      output : ABCDEFG12345
 */
package com.java8features.streamapi.problems;

import java.util.stream.Collectors;

public class SortPatternLettersDigits {
	public static void main(String[] args) {
		String input = "ACEBD534FG12";

		String letters = input.chars().filter(Character::isLetter).sorted().mapToObj(c -> String.valueOf((char) c))
				.collect(Collectors.joining());

		String digits = input.chars().filter(Character::isDigit).sorted().mapToObj(c -> String.valueOf((char) c))
				.collect(Collectors.joining());

		System.out.println(letters + digits);
	}
}
// Expected output: ABCDEFG12345
// Approach: Split characters into letters and digits, sort each stream, then join.
// Stream API: chars(), filter(), sorted(), mapToObj(), collect(), joining().
// Complexity: O(n log n) time; O(n) space for the resulting strings.
