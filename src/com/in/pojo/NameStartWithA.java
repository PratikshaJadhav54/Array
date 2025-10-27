package com.in.pojo;

public class NameStartWithA {

	public static void main(String[] args) {
		
		String[] nameofstudent= {"Pooja","Avinash","Mayur","Avishkar","Prakash"};
		
		for(int i=0;i<nameofstudent.length;i++)
		{
			if(nameofstudent[i].startsWith("A"))
			{
				System.out.println("Name Start with: "+nameofstudent[i]);
			}
		}
	}
}
