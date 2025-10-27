package com.in.array;

public class LinearSearch {

	public static void main(String[] args) {
		int[] arr= {24,657,-2,72,78,97};
		int target=97;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==target)
			{
				System.out.println("Linear Search Element is: "+arr[i]);
			}
		}
	}
}
