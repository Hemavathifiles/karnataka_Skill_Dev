package org.tnsif.cg.c2tc.super_this_instanceofDemo;


class Patient1 //parent class
{
	String patientID="P201";
	String name="Suresh";
	
	void showBill()
	{
		System.out.println("Patient ID: "+patientID);
		System.out.println("Name: "+name);
		
	}
}
class InsuredPatient1 extends  Patient1
{
	String insuranceCompany="Star Health";
	
	void showBill()
	{
		super.showBill();
		System.out.println("Insurance Company: "+insuranceCompany);
	}
}
public class SuperOnMethodDemo {

	public static void main(String[] args) {
		InsuredPatient1 inpatient=new InsuredPatient1();
		inpatient.showBill();

	}

}
