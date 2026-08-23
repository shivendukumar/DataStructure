package com.ds.array.problems;


//   Problem 4: Index of Minimum Element in the Array


public class Problem04 {

	public static void main(String[] args) {
		
		int arr[] = { 50, 40, 10, 1, 25, 15, 5 };
		
		int minIndex = findMinimumIndexInArray(arr);
		System.out.println("Minimum index of array is :: " + minIndex);
		
	}
	
	public static int findMinimumIndexInArray(int arr[]) {
		
		int index = 0;
		
		for(int i=0; i<arr.length; i++) {
			if(arr[index] > arr[i] ) {
				index = i;
			}
		}
		return index;
	}
}
