/*
 * Original Problem Statement:
 * 12.Create a HashMap<Integer,String> containing employee IDs and names. Use Stream API to print all entries.
 */
package com.java8features.streamapi.problems;

import java.util.HashMap;
import java.util.Map;

public class PrintHashMapEntries {
	public static void main(String[] args) {
		Map<Integer, String> employees = new HashMap<>();
		employees.put(101, "Asha");
		employees.put(102, "Rahul");
		employees.put(103, "Meera");

		employees.entrySet().stream()
				.forEach(entry -> System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue()));
	}
}
// Expected output: All three ID/name entries; HashMap does not guarantee order.
// Approach: entrySet() exposes key-value pairs; stream() processes the entries.
// Complexity: O(n) time and O(1) auxiliary space.
