package com.ds.array;

import java.util.Arrays;

//Delete the given Element from an Array

public class Lab07 {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50 };
		int element = 50;
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		deleteElement(arr, element);
		System.out.println("----");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	private static void deleteElement(int[] arr, int element) {

		int index = -1;
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] == element) {
				index = i;
				break;
			}
		}
		
		 // Element not found
	    if (index == -1) {
	        System.out.println("Element not found");
	        return;
	    }

		
		for(int i = index; i<arr.length-1; i++) {
			arr[i] = arr[ i+1]; 
					
		}
		
		arr[arr.length-1] = 0;

		System.out.println(Arrays.toString(arr));
	}
}
