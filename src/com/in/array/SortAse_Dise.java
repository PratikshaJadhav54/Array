package com.in.array;

import java.util.Arrays;

public class SortAse_Dise {

	public static void main(String[] args) {
		
		int[] ascendingOrderSort= {45,68,12,13,9};
		
		Arrays.sort(ascendingOrderSort);
		System.out.println("Ascending Order sorting: "+"\n"+Arrays.toString(ascendingOrderSort));
		
//		Arrays.sort(ascendingOrderSort,(a, b)-> b-a);     
//		ORRRR
		
		int[] desc = new int[ascendingOrderSort.length];
        for (int i = 0; i < ascendingOrderSort.length; i++) {
            desc[i] = ascendingOrderSort[ascendingOrderSort.length - 1 - i];
        }
		System.out.println("Descending order sorting: "+"\n"+Arrays.toString(desc));
	}
}
