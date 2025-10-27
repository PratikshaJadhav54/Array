package com.in.intermediate;

import java.util.Scanner;

public class CountArrayNum {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int[] arr= {1,2,3,4,2,5,6,3};
		int count=0;

		System.out.println("Enter your Number: ");
		int num=sc.nextInt();
		for(int i=0;i<arr.length-1;i++)
		{			
			if(arr[i]==num)
			{
				count++;
			}
		}
		System.out.println("element count is: "+count);
	}
}
