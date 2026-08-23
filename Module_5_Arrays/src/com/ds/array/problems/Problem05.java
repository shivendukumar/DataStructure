package com.ds.array.problems;


//   Problem 4: Index of Minimum Element in the Array


public class Problem05 {

	public static void main(String[] args) {
		
		int arr[] = { 50, 40, 10, 55, 25, 15, 50 };
		
		int minIndex = findMinimumValueInArray(arr);
		System.out.println("Minimum value of the given array is :: " + minIndex);
		
	}
	
	public static int findMinimumValueInArray(int arr[]) {
		
		int value = arr[0];
		
		for(int i=0; i<arr.length; i++) {
			if(value > arr[i] ) {
				value = arr[i];
			}
		}
		return value;
	}
}
