package org.tnsif.cg.c2tc.oops;

class Bank //Parent class
{
	void getLoanInterestRate()
	{
		System.out.println("General bank interest rate");
	}
}
class SBI1 extends Bank  //Sub class
{
	void getLoanInterestRate() {
		System.out.println("SBI interest rate:7%");

	}
}

class HDFC extends Bank //Sub class
{
	void getLoanInterestRate() {
		System.out.println("HDFC interest rate:7.6%");

	}
}

public class MethodOverridingDemo {

	public static void main(String[] args) {
		SBI1 sbi=new SBI1();
		sbi.getLoanInterestRate();
		
		HDFC hdfc=new HDFC();
		hdfc.getLoanInterestRate();

	}

}
