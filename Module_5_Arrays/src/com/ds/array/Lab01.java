package com.ds.array;

public class Lab01 {

	public static void main(String[] args) {
		
		// Create an array
		
		int arr [] = new int[5];
		
		// 2.find the Length of Array
		int length = arr.length;
		System.out.println("Array Length :: " + length);
		
		// 3.Access Elements of Array
		
		for(int i=0 ; i <length; i++) {
			System.out.println(arr[0]);
		}
		System.out.println("-------------");
		
		for(int v : arr) {
			System.out.println(v);
		}
		
		System.out.println("-------------");
		
		// 4. Initialize the Array
		
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		arr[3] = 40;
		arr[4] = 50;
		
		for(int v : arr) {
			System.out.println(v);
		}
		
		System.out.println("-----------------------");
	}
}
