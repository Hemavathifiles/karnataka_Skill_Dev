package org.tnsif.cg.c2tc.exceptionhandling;

public class TypesOfErrorsDemo {

	public static void main(String[] args) {
		int num1=20;
		int num2=30;
		
		int sum=add(num1,num2);
		
		System.out.println("Sum :"+sum);
		

	}
	public static int add(int num1,int num2)
	{
		return num1-num2;
	}

}
