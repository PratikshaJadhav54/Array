package com.in.array;

public class Sum_Avg_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] number= {23,45,34,78,67,66};
		float sum=0;
		for(int i=0;i<number.length;i++)
		{
			sum=sum+number[i];
		}
		System.out.println("Sum of all Number: "+sum);
		
		float avg=0;
		for(int j=0;j<number.length;j++)
		{
			avg=sum/number.length;
		}
		System.out.println("Average of all element is: "+avg);
	}

}
