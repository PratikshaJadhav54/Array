package com.in.array;

public class CountGreaterNumber {

	public static void main(String[] args) {
		
		int[] number= {213,45,36,89,45};
		int count=0;
		
		for(int i=0;i<number.length;i++)
		{
			if(number[i]>40)
			{
				count++;
				
			}
		}
		System.out.println("Number Grater than 40 is: "+count);
	}
}
