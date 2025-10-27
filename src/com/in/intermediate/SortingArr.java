package com.in.intermediate;

import java.util.Arrays;

public class SortingArr {

	public static void main(String[] args) {
		
		int[] arr= {23,6,78,89,90};
		boolean issorted=true;
		for(int i=0;i<arr.length-1;i++)
		{
//			Arrays.sort(arr);
			if(arr[i]>=arr[i+1])
				issorted=false;
			break;
		}
		if(issorted)
		{
			System.out.println("Array Sorting In Acesding Order");
		}
		else
		{
			System.out.println("Array Sorting In Desending Order");
		}
	}
}
