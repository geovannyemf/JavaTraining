package com.app.codechallenges.arraysmanipulation;

import java.util.ArrayList;
import java.util.List;

/**
 * Calculates and displays the proportion of positive, negative, and zero numbers
 * in an integer list, formatted to 6 decimal places.
 */
public class PlusMinus {
	/**
	 * Calculates the proportion of positive, negative, and zero numbers in a list.
	 * Prints each proportion on a separate line formatted to 6 decimal places.
	 * 
	 * @param arr list of integers to analyze
	 */
	public static void plusMinus(List<Integer> arr) {
//		System.out.println("Positives");
//		
//		arr.stream().filter(i -> i > 0).forEach(System.out::println);
//		System.out.println("Negatives");
//		arr.stream().filter(i -> i < 0).forEach(System.out::println);
//		System.out.println("Zero");
//		arr.stream().filter(i -> i == 0).forEach(System.out::println);
//		System.out.println((double)arr.stream().filter(i -> i > 0).count()/arr.size());
//		System.out.println((double)arr.stream().filter(i -> i < 0).count()/arr.size());
//		System.out.println((double)arr.stream().filter(i -> i == 0).count()/arr.size());
		
		
		float pos = (float)arr.stream().filter(i -> i > 0).count() / arr.size();
		float neg = (float)arr.stream().filter(i -> i < 0).count() / arr.size();
		float zer = (float)arr.stream().filter(i -> i == 0).count() / arr.size();
		System.out.println(String.format("%.6f", pos));
		System.out.println(String.format("%.6f", neg));
		System.out.println(String.format("%.6f", zer));
	}
	
	/**
	 * Main method that demonstrates the PlusMinus functionality.
	 * 
	 * @param arg command-line arguments (not used)
	 */
	public static void main(String arg[]) {
		List<Integer> arr = new ArrayList<Integer>();
//		arr = [-4, 3, -9, 0, 4, 1]
		arr.add(-4);
		arr.add(-3);
		arr.add(-9);
		arr.add(0);
		arr.add(4);
		arr.add(1);
		plusMinus(arr);
	}
}
