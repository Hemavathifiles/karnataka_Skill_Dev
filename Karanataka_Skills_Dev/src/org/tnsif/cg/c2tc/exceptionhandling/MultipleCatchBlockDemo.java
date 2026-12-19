package org.tnsif.cg.c2tc.exceptionhandling;

public class MultipleCatchBlockDemo {

	public static void main(String[] args) {
		int arr[]=new int[4]; //4elements (0,3)
		
		try {
			arr[9]=50/0;
		}catch(ArithmeticException e) {
			System.out.println("ArithmeticException"+ e.getMessage());
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException"+ e.getMessage());	
		}
	}

}
