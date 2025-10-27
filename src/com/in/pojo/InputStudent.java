package com.in.pojo;

import java.util.Scanner;

public class InputStudent {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter id: ");
		int id=sc.nextInt();
		
		System.out.println("Enter Student Name: ");
		String name=sc.next();
		
		System.out.println("Enter student marks: ");
		double mark=sc.nextDouble();
		
		Object[] studentData= {id,"name",mark};
		for(int i=0;i<studentData.length;i++)
		{
		System.out.println(studentData[i]);
		}
	}
}
