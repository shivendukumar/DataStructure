package com.ds.array;

import java.util.ArrayList;
import java.util.List;

public class Lab03 {

	public static void main(String[] args) {
		
		List<Integer> mylist = new ArrayList<>();
		mylist.add(10);
		mylist.add(20);
		mylist.add(30);
		mylist.add(40);
		
		for(Integer val : mylist) {
			System.out.println(val);
		}
		mylist.add(50);
		System.out.println("--------------");
		mylist.remove(Integer.valueOf(40));
		for(Integer val : mylist) {
			System.out.println(val);
		}
		System.out.println("---------------");
		System.out.println(mylist);
	}
}
