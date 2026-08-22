package com.ds.sorting;

import java.util.Arrays;

/**
 * Selection Sort
 */

public class Lab13 {

	public static void main(String[] args) {

		int arr[] = { 9, 5, 15, 12, 8, 3 };
		System.out.println(Arrays.toString(arr));
		selectionSort(arr);
		System.out.println(Arrays.toString(arr));
	}

	public static void selectionSort(int[] arr) {

		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			int min_index = i;
			for (int j = i + 1; j < n; j++) {
				if (arr[i] > arr[j]) 
					min_index = j;
				
			}
			if(i != min_index) {
				int temp = arr[min_index];
				arr[min_index] = arr[i];
				arr[i] = temp;
				System.out.println("swapping happen");
			}
		}

	}
}
