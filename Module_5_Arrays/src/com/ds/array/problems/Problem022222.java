package com.ds.array.problems;

import java.util.Arrays;

//Remove the Duplicates from Sorted Array

public class Problem022222 {

	public static void main(String[] args) {
		int arr[] = { 0,0,10, 10, 20, 20, 20, 30, 40, 40, 40 };
		System.out.println(Arrays.toString(arr));
		int count = removeDuplicates(arr);
		System.out.println("count is :: " + count);
	}
	
	public static int removeDuplicates(int [] arr) {
		
		int n = arr.length;
		
		if (n == 0) {
            return 0;
        }
		
		int temp = 1; 
		
		for(int i =1; i<n; i++) {
			if(arr[i] != arr[temp-1]) {
				arr[temp] = arr[i];
				temp++;
			}
			arr[i]= 0;
		}
		
		 // Fill remaining positions with 0
        for (int i = temp; i < n; i++) {
            arr[i] = 0;
        }
        
		System.out.println(Arrays.toString(arr));
		return temp;
	}
}
