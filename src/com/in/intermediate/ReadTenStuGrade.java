package com.in.intermediate;

import java.util.Scanner;

public class ReadTenStuGrade {

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		for(int i=1;i<=10;i++)
		{
		System.out.println("Enter Your Marks"+i+" ");
		int mark=scanner.nextInt();
		
		if(mark>=90)
		{
			System.out.println("A");
		}
		else if(mark>=80)
		{
			System.out.println("B");
		}
		else if(mark>=70)
		{
			System.out.println("C");
		}
		else if(mark>=60)
		{
			System.out.println("D");
		}
		else
		{
			System.out.println("F");
		}
	}
     }
}
