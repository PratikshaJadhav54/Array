package com.in.array;

public class DifferenceLarg_Smal {

	public static void main(String[] args) {
		
		int[] number= {46,56,48,9,12,7};
		int greater=number[0],smallest=number[0];
		for(int i=0;i<number.length;i++)
		{
			if(number[i]>greater)
			{
				greater=number[i];
			}
			if(number[i]<smallest)
			{
				smallest=number[i];
			}
		}
		System.out.println("Greater number is: "+greater);
		System.out.println("Smallest number is: "+smallest);
		int difference=greater-smallest;
		System.out.println("Difference in two number: "+difference);
	}

}
