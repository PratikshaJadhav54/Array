package com.in.array;

public class CommonElement {

	public static void main(String args[])
	{
		int[] arr1= {1,23,36,62,4,7};
		int[] arr2= {1,36,7,67,87,5};
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr2.length;j++)
			{
				if(arr1[i]==arr2[j])
				{
					System.out.println(arr1[i]+" ");
					break;
				}
			}
		}
	}
}
