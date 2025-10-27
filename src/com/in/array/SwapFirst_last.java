package com.in.array;

import java.util.Arrays;

public class SwapFirst_last {

	public static void main(String[] args) {
		
		int[] numbers= {21,346,6,83};
		int temp=0;
			temp=numbers[0];
			numbers[0]=numbers[numbers.length-1];
			numbers[numbers.length-1]=temp;
			System.out.println("Swap element in first to last: "+"\n"+Arrays.toString(numbers));
		
	}
}
