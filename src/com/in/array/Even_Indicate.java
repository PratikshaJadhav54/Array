package com.in.array;

public class Even_Indicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] even= {12,34,56,56,37,23,87};
		for(int i=0;i<even.length;i++)
		{
		   if(i%2==0)
		   {
			   System.out.println("Index of "+i+": "+even[i]);
		   }
		}
	}

}
