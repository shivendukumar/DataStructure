package com.ds.array.problems;


//  Problem 7: Contains Duplicates (LC-217)


public class Problem07A {

	public static void main(String[] args) {
		
		int arr[] = {1,3,4,2};
		
		boolean val = isArrayContainsDuplicates(arr);
		
		System.out.println("Is This array contains Duplicates :: " + val);
	}
	
	public static boolean isArrayContainsDuplicates(int arr[]) {
		
		for(int i=0; i<arr.length-1; i++) {
			for(int j = i+1; j< arr.length; j++) {
				
				if(arr[i] == arr[j]) {
					return true;
				}
			}
		}
		return false;
	}
}
