package com.in.array;

import java.util.Scanner;

public class Createarr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] array=new int[10];
		array[0]=10;
		array[1]=20;
		array[2]=30;
		array[3]=40;
		array[4]=50;
		array[5]=60;
		array[6]=70;
		array[7]=80;
		array[8]=90;
		array[9]=100;
		System.err.println("Create 10 number interger array,initialize & print Element: ");
		System.out.println(array[0]);
		System.out.println(array[1]);
		System.out.println(array[2]);
		System.out.println(array[3]);
		System.out.println(array[4]);
		System.out.println(array[5]);
		System.out.println(array[6]);
		System.out.println(array[7]);
		System.out.println(array[8]);
		System.out.println(array[9]);
		
//		int[] num= {12,34,45,67,75,23,12,12,23,34};
//		for(int i=0;i<num.length;i++)
//		{
//			
//		}
//		System.out.println("10 integer number: ");
//		System.out.println(num[0]);
//		System.out.println(num[1]);
//		System.out.println(num[2]);
//		System.out.println(num[3]);
//		System.out.println(num[4]);
//		System.out.println(num[5]);
//		System.out.println(num[6]);
//		System.out.println(num[7]);
//		System.out.println(num[8]);
//		System.out.println(num[9]);
		
		System.err.println("Read 5 interger value from user and print: ");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first array number:");
		int first=sc.nextInt();
		
		System.out.println("Enter second array number: ");
		int second=sc.nextInt();
		
		System.out.println("Enter third array number: ");
		int third=sc.nextInt();
		
		System.out.println("Enter fourth array number: ");
		int forth=sc.nextInt();
		
		System.out.println("Enter fifth array number: ");
		int fifth=sc.nextInt();
		
		int[] array1= {first,second,third,forth,fifth};
		System.out.println("Your Given array is: ");
		System.out.println(array1[0]);
		System.out.println(array1[1]);
		System.out.println(array1[2]);
		System.out.println(array1[3]);
		System.out.println(array1[4]);
		
		
		
		
	}

}
