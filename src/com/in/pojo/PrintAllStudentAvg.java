package com.in.pojo;

public class PrintAllStudentAvg {

	public static void main(String[] args) {
		
		String[] studentName= {"Mohan","Ram","Raju","Pritesh","Pawan"};
		double[] mark= {89,90,50,60,78};
		
		double sum=0;
		for(int i=0;i<studentName.length;i++)
		{
			sum+=mark[i];
		}
		
		
		double average=sum/studentName.length;
		System.out.println("Average of All Student: "+average);
	}
}
