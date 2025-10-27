package com.in.array;

public class RotateArrayByOne {

	public static void main(String[] args) {
		
		int[] arr= {12,34,76,78};
		int temp=arr[arr.length-1];
		
		for(int i=arr.length-1;i>0;i--)
		{
		    arr[i]=arr[i-1];	
		}
		
		arr[0]=temp;
		
		for(int num:arr)
		{
			System.out.println(num+" ");
		}
	}
}
