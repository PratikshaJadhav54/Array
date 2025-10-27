package com.in.array;

import java.util.Arrays;

public class ReplaceNegNumber {

	public static void main(String[] args) {
		
		int[] number= {12,-2,45,-3,-23,23};
		System.out.println("Replacing Negative Number are: ");
		for(int i=0;i<number.length;i++)
		{
			if(number[i]<0)
			{
				number[i]=0;
			}
			System.out.println(number[i]);
		}
	}
}
