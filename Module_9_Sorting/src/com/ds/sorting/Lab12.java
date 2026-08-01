package com.ds.sorting;

import java.util.Arrays;

public class Lab12 {

	public static void main(String[] args) {
		
		int arr []= {9,5,15,12,8,3};
		System.out.println(Arrays.toString(arr));
		bubbleSort(arr);
	}
	
	public static void bubbleSort(int [] a) {
		
		int n = a.length;
		
		for(int pass = 0 ; pass < n-1 ; pass ++) {
			System.out.println("Pass number is :: " + pass);
			for(int j =0; j < n-pass-1 ; j++) {
				if(a[j] > a[j+1]) {
					int temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
				System.out.println("Pass number "+ pass + " => " + Arrays.toString(a));
			}
		}
		System.out.println(Arrays.toString(a));
		
	}
}
