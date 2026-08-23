package com.ds.array.problems;


// Problem 2: Index of Maximum Element in the Array


public class Problem02 {

	public static void main(String[] args) {
		
		int arr[] = {50,40,20,70,25,15};
		
		int max = findMaximumValueInArray(arr);
		System.out.println("Maximum value of array is :: "+ max);
		
	}
	
	public static int findMaximumValueInArray(int [] arr) {
		
		int index = 0;
		
		for(int i=0; i< arr.length; i++) {
			if(arr[i] > arr[index]) {
				index = i;
			}
		}
		return index;
	}
}




//public static int findMaximumValueInArray(int [] arr) {
//	
//	int max = arr[0];
//	
//	for(int i=0; i< arr.length; i++) {
//		if(arr[i] > max) {
//			max = arr[i];
//		}
//	}
//	return max;
//}