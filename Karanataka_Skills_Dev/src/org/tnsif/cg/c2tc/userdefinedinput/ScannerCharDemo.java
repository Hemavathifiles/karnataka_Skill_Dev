package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
public class ScannerCharDemo {

	public static void main(String[] args) {
     Scanner input=new Scanner(System.in);
     System.out.println("Enter the string");
     char ch=input.next().charAt(0);
     System.out.println("The first charcter of the string is  :" +ch);
     input.close();
     

	}

}
