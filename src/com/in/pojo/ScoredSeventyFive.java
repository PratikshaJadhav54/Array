package com.in.pojo;

import java.util.Scanner;

public class ScoredSeventyFive {

	public static void main(String[] args) {
		
		String[] names= {"pooja","pratiksha","Nikita","Divya","Prathmesh","mauli"};
		int[] marks= {80,70,75,23,89,99};
		
		for(int i=0;i<names.length;i++)
		{
			if(marks[i]>75)
			{
			System.out.println("Name of Student is "+names[i]+" & Marks is: "+marks[i]);
			}
		}
		
		
	}
}
