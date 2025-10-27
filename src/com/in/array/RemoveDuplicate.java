package com.in.array;

public class RemoveDuplicate {

public static void main(String[] args) {
	
	int[] arr= {23,2,4,3,2,4,3};
	int[] arr1=new int[arr.length];
	int index=0;
	
	for(int i=0;i<arr.length;i++)
	{
		boolean flag=false;
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[i]==arr[j])
			{
				flag=true;
				break;
			}
		}
		if(!flag)
		{
			arr1[index++]=arr[i];
		}
	}
	for(int k=0;k<index;k++)
	{
		System.out.println(arr1[k]+" ");
	}
}
}
