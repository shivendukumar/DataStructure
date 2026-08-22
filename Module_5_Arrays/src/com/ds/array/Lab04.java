package com.ds.array;


// Array Operations

//Search for given Element in the Unsorted Array

public class Lab04 {

	public static void main(String[] args) {
		int arr[] = { 25, 10, 5, 15, 30, 20, 50 };
		int element = 25;
		
		linearSearch(arr, element);
	}
	
	public static void linearSearch(int arr[], int element) {
		
		for(int i = 0 ; i< arr.length; i++) {
			if(arr[i] == element) {
				System.out.println("Yes, Array contions element :: "+ element);
			}
		}
	}
}
