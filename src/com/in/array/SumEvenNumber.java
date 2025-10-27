package com.in.array;

public class SumEvenNumber {

	public static void main(String[] args) {
		int[] evennumber= {12,34,45,27,23,66};
		int sum=0;
		for(int i=0;i<evennumber.length;i++)
		{
			if(evennumber[i]%2==0)
			{
				sum+=evennumber[i];
			}
		}
		System.out.println("Sum of Only Even number is: "+sum);
	}
}
