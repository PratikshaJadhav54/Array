package com.in.array;

public class MergeTwoarr {
	public static void main(String[] args) {
		
		int[] arr1= {24,67,89,78,45};
		int[] arr2= {45,36,27,67,23};
		int[] arr3= new int[arr1.length+arr2.length];
		
		
		for(int i=0;i<arr1.length;i++)
		{
			  arr3[i]=arr1[i];						
		}
		for(int i=0;i<arr2.length;i++)
		{
			  arr3[arr1.length+i]=arr2[i];	
		} 
		
		
	System.out.println("Merge array: ");
	for(int num:arr3)
	{
		System.out.println(num+" ");
	}

}
}

