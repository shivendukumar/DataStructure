package com.ds.array;

import java.util.Arrays;

//Delete the Element at given position in an Array

public class Lab06 {

	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 40, 50 };
		int position = 3;

		System.out.println(Arrays.toString(arr));

		deleteElementAtGivenPosition(arr, position);
	}

	private static void deleteElementAtGivenPosition(int[] arr, int position) {
		int l = arr.length - 1;

		// Convert 1-based position to 0-based index
		int index = position - 1;

		if (position < 1 || position > arr.length) {
			System.out.println("Invalid position");
			return;
		}

		// Shift elements to the left
		for (int i = index; i < l; i++) {
			arr[i] = arr[i + 1];
		}

		// Remove last duplicate value
		arr[l] = 0;

		System.out.println(Arrays.toString(arr));
	}
}
