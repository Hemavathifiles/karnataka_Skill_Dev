package org.tnsif.cg.c2tc.oops;

class BankAccount2 //parent class
{
	double balance=20000;
	void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			System.out.println("Deposit successful");
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
}

class SavingAccount extends BankAccount2 //sub class
{
	void calculateInterest()
	{
		double interest=balance*5/100;
		System.out.println("Interest "+interest);
	}
}
class CurrentAccount extends BankAccount2 //sub class
{
	void withDraw(double amount)
	{
		double overdraftLimit=10000;
		
		if(amount<=balance+overdraftLimit)
		{
			balance=balance-amount;
			System.out.println("Withdraw successful");
			System.out.println("balance: "+balance);
			
		}
		else
		{
			System.out.println("Overdraft limit exceeded");
		}
	}
}

public class HierarchicalInheritanceDemo {

	public static void main(String[] args) {
		SavingAccount savings=new SavingAccount();
		savings.deposit(10000);
		savings.calculateInterest();
		
		CurrentAccount current=new CurrentAccount();
		current.deposit(20000);
		current.withDraw(200);

	}

}
