package com.in.pojo;

public class PrintStuScoredSeventyFive {

	public static void main(String[] args) {
		
		String[] studentname= {"Rahul","Radha","Mohan","Raju","Priti"};
		int[] mark= {45,78,89,45,23};
		
		for(int i=0;i<mark.length;i++)
		{
			if(mark[i]>75)
			{
			System.out.println("Student Name of how scored above 75 is: "+studentname[i]);	
			}
		}
	}
}
