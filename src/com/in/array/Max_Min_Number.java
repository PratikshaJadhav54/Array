package com.in.array;

public class Max_Min_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.err.println("Find maximum value in array: ");
		int[] num= {102,1003,59,300};
		int max=num[0];
		for(int i=0;i<num.length;i++)
		{
			if(num[i]>max)
			{
				max=num[i];
			}
		}
		System.out.println("Maximum number in array is: "+max);
		
		System.err.println("\nFind Minimum value in array: ");
		int[] number= {23,45,56,11};
		int min=number[0];
		for(int j=0;j<number.length;j++)
		{
			if(number[j]<min)
			{
				min=number[j];
			}
		}
		System.out.println("Minimum number in array is: "+min);
	}

}
