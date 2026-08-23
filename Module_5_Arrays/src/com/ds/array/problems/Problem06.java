package com.ds.array.problems;

import java.util.Arrays;

// Problem 6: Print Extreme Elements


public class Problem06 {

	public static void main(String[] args) {
		
		int arr[] = {10,20,30,40,50,60,70,80,90};
		
		System.out.println(Arrays.toString(arr));
		
		printextreme(arr);
	}
	
	public static void printextreme(int arr[]) {
		
		int start =0;
		int end = arr.length-1;
		
		while(start <= end) {
			
			if(start == end) {
				System.out.println(arr[start]);
				return;
			}
			else {
				System.out.println(arr[start]);
				System.out.println(arr[end]);
				
				start ++;
				end --;
			}
			
			
		}
	}
}


// Improved code

//public static void printextreme(int arr[]) {
//
//    int start = 0;
//    int end = arr.length - 1;
//
//    while (start <= end) {
//
//        System.out.println(arr[start]);
//
//        if (start != end) {
//            System.out.println(arr[end]);
//        }
//
//        start++;
//        end--;
//    }
//}
