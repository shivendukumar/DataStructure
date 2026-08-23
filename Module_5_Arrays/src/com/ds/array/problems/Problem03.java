package com.ds.array.problems;

// Problem 3: Find Maximum Element in the Array

public class Problem03 {

	public static void main(String[] args) {

		int arr[] = { 50, 40, 20, 70, 25, 15 };

		int maxValue = findMaximumValueInArray(arr);
		System.out.println("Maximum value of array is :: " + maxValue);

	}

	public static int findMaximumValueInArray(int[] arr) {

		int max = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}
}
