package com.in.array;

public class Copy_All {

	public static void main(String[] args) {
		
		int[] firstelement= {22,35,56,46,90};
		int[] secondelement=new int[firstelement.length];
		 System.out.println("Copy Element one array into another array: ");
		for(int i=0;i<firstelement.length;i++)
		{
			 secondelement[i]= firstelement[i];
			 System.out.println(secondelement[i]);
		}
		
	}
}
