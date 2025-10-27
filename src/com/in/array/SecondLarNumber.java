package com.in.array;

import java.util.Arrays;

public class SecondLarNumber {

	public static void main(String[] args) {
		
		int[] arr= {12,56,8,899,300};
		
		Arrays.sort(arr);
		int secondLargestNumber=arr[arr.length-2];
		System.out.println("Second Largest element in array: "+secondLargestNumber);
		
	}
}
