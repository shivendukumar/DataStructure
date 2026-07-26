package com.ds.array;

import java.util.Arrays;

/**
 * Problem 1: Reverse the given Array
 */


public class Problem01 {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,4,5,6,7,8,9};
		System.out.println(Arrays.toString(arr));
		System.out.println("-------------------------------");
		reverseArray(arr);
	}
	
	public static void reverseArray(int [] arr) {
		int end = arr.length-1;
		int start = 0;
		
		while(start < end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start ++;
			end --;
		}
		System.out.println(Arrays.toString(arr));
	}
}
