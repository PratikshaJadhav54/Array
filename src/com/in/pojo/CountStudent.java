package com.in.pojo;

public class CountStudent {

	public static void main(String[] args) {
		
		String[] name= {"raju","mohan","ram","natasha","radha"};
		int[] marks= {40,44,23,12,89};
		int count=0;
		
	     for(int i=0;i<name.length;i++)
	     {
	    	 if(marks[i]>=40)
	    	 {
	    		 count++;
	    	 }
	     }
	     System.out.println("Number Of Student who Scored Marks as greater than 40 is: "+count);
		
	}
}
