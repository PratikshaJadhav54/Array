package com.in.array;

public class Positive_Negetive_Num {

	public static void main(String[] args) {
		
		int[] number= {12,-12,67,-90,67,8};
		int positive=0,negative=0;
		for(int i=0;i<number.length;i++)
		{
			if(number[i]>0)
			{
				positive++;
			}
			else
			{
				negative++;
			}
		}
		System.out.println("positive number is: "+positive);
		System.out.println("Negative number is: "+negative);
		
	}
}
