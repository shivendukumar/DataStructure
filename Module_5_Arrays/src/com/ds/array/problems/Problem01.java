package com.ds.array.problems;

import java.util.Arrays;

//Reverse the given Array


public class Problem01 {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50 };
		
		System.out.println(Arrays.toString(arr));
		System.out.println( "\n ");
		reverse(arr);
	}

	private static void reverse(int[] arr) {

		int start = 0;
		int end = arr.length-1;
		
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
