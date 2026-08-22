package com.ds.array;

import java.util.Arrays;

//Insert the Element at given position in an Array
//If Capacity is not there Dont Insert


public class Lab05A {

	public static void main(String[] args) {
		int arr[] = new int[5];
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		arr[3] = 40;
		arr[4] = 50;
		int element = 99;
		int position = 3;
		
		System.out.println(Arrays.toString(arr));
		System.out.println("-----------------");
		//Insert the Element at given position in an Array
		// If Capacity is not there Dont Insert
		int [] newarr = insertElement(arr, element, position);
		System.out.println(Arrays.toString(newarr));
	}
	
	public static int[] insertElement(int arr[], int element, int position) {
		
		for(int i=0; i< arr.length; i++) {
			if(i== position) {
				arr[i] = element;
			}
		}
		return arr;
	}
}
