package com.in.array;

public class CountOddEven {

	public static void main(String[] args) {
		
		int[] number= {23,45,34,78,67,66,88,11};
		int even=0,odd=0;
		for(int i=0;i<number.length;i++)
		{
			if(number[i]%2==0)
			{
				even++;
			}
			else 
			{
				odd++;
			}
		
		}

		System.out.println("Number is Even: "+even);
		System.out.println("Number is Odd: "+odd);
	}
}
