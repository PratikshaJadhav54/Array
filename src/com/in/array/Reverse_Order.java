package com.in.array;

public class Reverse_Order {

	 public static void main(String[] args) {
		    int[] number= {23,56,67,58,45};
		    for(int i=number.length-1;i>=0;i--)
		    {
		    	System.out.println(number[i]);
		    }
		    
		    String name="Pooja";
		    for(int i=name.length()-1;i>=0;i--)
		    {
		    	char c=name.charAt(i);
		    	System.out.print(c);
		    }
		    
	}
}
